package com.sena.colplinista.controller;

import com.sena.colplinista.dto.CursoDTO;
import com.sena.colplinista.dto.EstudianteForm;
import com.sena.colplinista.dto.MatriculaDTO;

import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Matricula;
import com.sena.colplinista.model.Rol;
import com.sena.colplinista.model.Usuario;

import com.sena.colplinista.model.Matricula.EstadoSeguro;
import com.sena.colplinista.service.*;
import com.stripe.model.checkout.Session;

import jakarta.servlet.http.HttpSession;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/matricula")
public class MatriculaController {

	@Autowired
	private ICursoService cursoService;

	@Autowired
	private IEstudianteService estudianteService;

	@Autowired
	private IMatriculaService matriculaService;

	@Autowired
	private IRolService rolService;

	@Autowired
	private CloudinaryService cloudinaryService; // ✅ USAR CLOUDINARY

	@Autowired
	private IUsuarioService usuarioService;

	@Autowired
	private StripeService stripeService;

	// =============================================================
	// FORMULARIO DE MATRÍCULA
	// =============================================================
	@GetMapping("")
	public String mostrarFormularioMatricula(Model model, HttpSession session) {

		Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuario == null)
			return "redirect:/login";

		MatriculaDTO dto = new MatriculaDTO();

		Estudiante estudianteBD = estudianteService.findByDocumento(usuario.getDocumento());

		if (estudianteBD != null) {
			dto.setEstudiante(new EstudianteForm(estudianteBD));
		} else {
			dto.setEstudiante(new EstudianteForm());
			dto.getEstudiante().setDocumento(usuario.getDocumento());
			dto.getEstudiante().setEmail(usuario.getEmail());
			dto.getEstudiante().setApellidos(usuario.getApellidos());
			dto.getEstudiante().setNombres(usuario.getNombres());
			dto.getEstudiante().setTipoDoc(usuario.getTipoDoc());
			dto.getEstudiante().setCelular(usuario.getCelular());
			dto.getEstudiante().setDireccion(usuario.getDireccion());
		}

		dto.setCurso(new CursoDTO());
		dto.setYearAcademic(Calendar.getInstance().get(Calendar.YEAR));

		model.addAttribute("usuario", usuario);
		model.addAttribute("matricula", dto);
		model.addAttribute("cursosList", cursoService.findAll());

		return "usuario/matricula";
	}

	@InitBinder
	public void binder(WebDataBinder binder) {
		binder.setDisallowedFields("documentos");
	}

	// =============================================================
	// PROCESAR MATRÍCULA
	// =============================================================
	@PostMapping("/procesar")
	public String procesarMatricula(@ModelAttribute("matricula") MatriculaDTO dto,
			@RequestParam("documentos") List<MultipartFile> archivos, HttpSession session,
			RedirectAttributes redirect) {

		try {

			Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
			if (usuario == null)
				return "redirect:/login";

			// 1️⃣ Buscar o crear estudiante
			Estudiante estudiante = estudianteService.findByDocumento(dto.getEstudiante().getDocumento());
			boolean esNuevo = (estudiante == null);

			if (esNuevo)
				estudiante = new Estudiante();

			EstudianteForm form = dto.getEstudiante();

			estudiante.setDocumento(form.getDocumento());
			estudiante.setNombres(form.getNombres());
			estudiante.setApellidos(form.getApellidos());
			estudiante.setTipoDoc(form.getTipoDoc());
			estudiante.setEmail(form.getEmail());
			estudiante.setCelular(form.getCelular());
			estudiante.setDireccion(form.getDireccion());
			estudiante.setEstado(Estudiante.EstadoEstudiante.ACTIVO);
			estudiante.setUsuario(usuario);

			estudiante.setNombreTutor(dto.getNombreTutor());
			estudiante.setDocumentoTutor(dto.getDocumentoTutor());
			estudiante.setTelefonoTutor(dto.getTelefonoTutor());
			estudiante.setEmailTutor(dto.getEmailTutor());
			estudiante.setOcupacionTutor(dto.getOcupacionTutor());

			if (esNuevo) {
				Rol rolEstudiante = rolService.findById(4)
						.orElseThrow(() -> new RuntimeException("Rol estudiante no existe"));
				usuario.setRol(rolEstudiante);

				// ✔ Guardar el cambio de rol en la base de datos
				usuarioService.save(usuario);
			}

			// 2️⃣ Curso
			Curso curso = cursoService.findById(dto.getCurso().getIdCurso())
					.orElseThrow(() -> new RuntimeException("Curso no encontrado"));

			estudiante.setCurso(curso);

			estudiante = estudianteService.save(estudiante);

			// 3️⃣ Crear matrícula
			Matricula nueva = new Matricula();
			nueva.setEstudiante(estudiante);
			nueva.setCurso(curso);
			nueva.setEstadoSeguro(EstadoSeguro.PENDIENTE);
			nueva.setObservaciones(dto.getObservaciones());
			nueva.setYearAcademic(dto.getYearAcademic());
			nueva.setFechaMatricula(new Date());

			// 4️⃣ SUBIR ARCHIVOS A CLOUDINARY
			List<String> urls = new ArrayList<>();

			if (archivos != null && !archivos.isEmpty()) {

				String carpeta = "matriculas/" + estudiante.getDocumento(); // Carpeta por estudiante

				for (MultipartFile archivo : archivos) {
					if (!archivo.isEmpty()) {
						String url = cloudinaryService.uploadFile(archivo, carpeta);
						urls.add(url);
					}
				}
			}

			nueva.setDocumentos(urls);

			matriculaService.save(nueva);

			redirect.addFlashAttribute("matriculaSuccess", true);
			return "redirect:/estudiante";

		} catch (Exception e) {
			e.printStackTrace();
			redirect.addFlashAttribute("matriculaError", e.getMessage());
			return "redirect:/matricula";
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

		return "success"; // Ruta a la vista
	}

}
