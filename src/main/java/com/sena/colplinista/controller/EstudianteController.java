package com.sena.colplinista.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Matricula;
import com.sena.colplinista.model.Usuario;
import com.sena.colplinista.repository.IMatriculaRepository;
import com.sena.colplinista.service.IEstudianteService;
import com.sena.colplinista.service.StripeService;
import com.stripe.model.checkout.Session;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/estudiante")
public class EstudianteController {

	@Autowired
	private IEstudianteService estudianteService;

	@Autowired
	private IMatriculaRepository matriculaRepository;

	@Autowired
	private StripeService stripeService;

	@GetMapping("")
	public String vistaEstudiante(HttpSession session, Model model) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/login";

		// ✔ Buscar el estudiante por el usuario, NO por documento
		Estudiante estudiante = estudianteService.findByUsuario(usuario);

		if (estudiante == null) {
			model.addAttribute("error", "No existe un estudiante asociado al usuario.");
			return "/estudiante/sin-estudiante"; // o redirige a matrícula
		}

		model.addAttribute("estudiante", estudiante);

		// ✔ Obtener la matrícula más reciente por estudiante
		Matricula matricula = matriculaRepository
				.findTopByEstudiante_DocumentoOrderByFechaMatriculaDesc(estudiante.getDocumento()).orElse(null);

		model.addAttribute("matricula", matricula);

		if (matricula == null) {
			model.addAttribute("pagoPendiente", false);
			return "/estudiante/estudiante";
		}

		// ✔ Verificar si el pago del seguro está pendiente
		boolean pagoPendiente = matricula.getEstadoSeguro() == Matricula.EstadoSeguro.PENDIENTE;

		model.addAttribute("pagoPendiente", pagoPendiente);

		if (pagoPendiente) {

			try {
				long valorSeguro = 20000L; // Aquí pones el valor del pago

				Session stripeSession = stripeService.createCheckoutSessionSoloMatricula(valorSeguro,
						matricula.getIdMatricula());

				model.addAttribute("stripeUrl", stripeSession.getUrl());

			} catch (Exception e) {
				e.printStackTrace();
				model.addAttribute("stripeError", "No se pudo generar el enlace de pago.");
			}
		}

		return "/estudiante/estudiante";
	}

	// --------------------------
	// DESCARGAR PLANTILLA
	// --------------------------
	@GetMapping("/plantilla")
	public ResponseEntity<Resource> descargarPlantilla() throws IOException {

		// Ruta del archivo en resources/plantillas/
		ClassPathResource plantilla = new ClassPathResource("plantilla/plantilla_estudiantes.xlsx");

		HttpHeaders headers = new HttpHeaders();
		headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=plantilla_estudiantes.xlsx");

		return ResponseEntity.ok().headers(headers).contentLength(plantilla.contentLength())
				.contentType(
						MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
				.body(new InputStreamResource(plantilla.getInputStream()));
	}

	// ===================== VALIDACIÓN DE SESIÓN =====================
	@SuppressWarnings("unused")
	private boolean validarSesionDocente(HttpSession session) {
		Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
		return usuarioLogueado != null && usuarioLogueado.getRol() != null
				&& "ESTUDIANTE".equalsIgnoreCase(usuarioLogueado.getRol().getTipoRol());
	}

}