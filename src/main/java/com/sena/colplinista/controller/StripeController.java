package com.sena.colplinista.controller;

import com.sena.colplinista.model.Matricula;
import com.sena.colplinista.repository.IMatriculaRepository;
import com.sena.colplinista.service.StripeService;
import com.stripe.model.checkout.Session;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.Map;

@RestController
@RequestMapping("/api/stripe")
@CrossOrigin("*")
public class StripeController {

	@Autowired
	private StripeService stripeService;

	@Autowired
	private IMatriculaRepository matriculaRepository;

	// ============================================================
	// 1️⃣ CREAR SESIÓN DE PAGO
	// ============================================================
	@SuppressWarnings("unused")
	@PostMapping("/checkout/{idMatricula}")
	public ResponseEntity<?> createCheckoutSession(@PathVariable Integer idMatricula) {
		try {
			// Validar matrícula
			Matricula matricula = matriculaRepository.findById(idMatricula)
					.orElseThrow(() -> new RuntimeException("No existe matrícula con ID: " + idMatricula));

			// Precio fijo del seguro — 7.000 COP
			Long montoSeguro = 700000L;

			// Crear sesión en Stripe
			Session session = stripeService.createCheckoutSessionSoloMatricula(montoSeguro, idMatricula);

			return ResponseEntity.ok(Map.of("url", session.getUrl(), "sessionId", session.getId()));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
		}
	}

	// ============================================================
	// 2️⃣ CONFIRMAR PAGO (desde front)
	// ============================================================
	@PostMapping("/status")
	public ResponseEntity<?> checkPaymentStatus(@RequestBody Map<String, String> body) {
		try {
			String sessionId = body.get("sessionId");

			if (sessionId == null)
				return ResponseEntity.badRequest().body(Map.of("error", "Falta sessionId"));

			// Obtener sesión desde Stripe
			Session session = stripeService.retrieveSessionStatus(sessionId);

			boolean pagado = "paid".equals(session.getPaymentStatus());

			if (!pagado)
				return ResponseEntity.ok(Map.of("success", false));

			// ====================================================
			// ⭐ Recuperar ID matrícula desde metadata
			// ====================================================
			String idMatriculaStr = session.getMetadata().get("idMatricula");

			if (idMatriculaStr == null)
				return ResponseEntity.status(500).body(Map.of("error", "Stripe no devolvió idMatricula"));

			Integer idMatricula = Integer.parseInt(idMatriculaStr);

			Matricula matricula = matriculaRepository.findById(idMatricula)
					.orElseThrow(() -> new RuntimeException("ID matrícula inválido: " + idMatricula));

			// Actualizar matrícula
			matricula.setEstadoSeguro(Matricula.EstadoSeguro.PAGO);
			matricula.setFechaPagoSeguro(new Date());
			matricula.setReferenciaPago(session.getPaymentIntent());

			matriculaRepository.save(matricula);

			return ResponseEntity
					.ok(Map.of("success", true, "matriculaId", idMatricula, "stripeRef", session.getPaymentIntent()));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
		}
	}

	@GetMapping("/success")
	public String pagoSuccess(@RequestParam("session_id") String sessionId, Model model) {

		try {
			Session session = stripeService.retrieveSessionStatus(sessionId);

			model.addAttribute("paymentStatus", session.getPaymentStatus());
			model.addAttribute("amountTotal", session.getAmountTotal() / 100);
			model.addAttribute("currency", session.getCurrency());

		} catch (Exception e) {
			model.addAttribute("error", "No se pudo validar el pago.");
		}

		return "success"; // ✔ Correcto
	}

}
