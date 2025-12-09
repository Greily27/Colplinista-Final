package com.sena.colplinista.controller;

import com.sena.colplinista.model.Usuario;
import com.sena.colplinista.service.IUsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller // Definir como un controlador Spring
@RequestMapping("/usuario") // Mapea todas las rutas de este controlador bajo /usuario
public class UsuarioController {

	@Autowired // Inyecta automáticamente la dependencia del servicio de usuario
	private IUsuarioService usuarioService;

	// Maneja la solicitud GET para mostrar la página de login/registro
	@GetMapping("/sesion")
	public String sesion() {
		return "usuario/sesion"; // Retorna la vista sesion.html ubicada en templates/usuario
	}

	@GetMapping("/panel")
	public String panelUsuario(Model model, Authentication auth) {
		Usuario usuario = (Usuario) auth.getPrincipal();
		model.addAttribute("usuario", usuario);
		return "panel/panelUsuario";
	}

	// Maneja la solicitud POST para registrar un nuevo usuario
	@PostMapping("/save")
	public String registrarUsuario(@ModelAttribute Usuario usuario, // Vincula los datos del formulario al objeto
																	// usuario
			@RequestParam(value = "fotoFile", required = false) MultipartFile fotoFile, // Captura el archivo de imagen
																						// y es opcional
			RedirectAttributes redirectAttributes) { // Permite pasar atributos entre redirecciones
		try {
			// Verifica si el número de documento ya existe en la base de datos
			if (usuarioService.findByDocumento(usuario.getDocumento()).isPresent()) {
				redirectAttributes.addFlashAttribute("registroError", "El documento ya está registrado");
				return "redirect:/usuario/sesion"; // Redirige a la página de sesión
			}

			// Verifica si el correo electrónico ya está registrado en el sistema
			if (usuarioService.findByEmail(usuario.getEmail()).isPresent()) {
				redirectAttributes.addFlashAttribute("registroError", "El correo ya está registrado"); // Agrega mensaje
																										// de error
				return "redirect:/usuario/sesion"; // Redirige a la página de sesión
			}

			// Procesa la imagen de perfil si se proporcionó un archivo
			if (fotoFile != null && !fotoFile.isEmpty()) {
				String nombreArchivo = usuarioService.guardarImagen(fotoFile, null); // Guarda la imagen y obtiene el
																						// nombre del archivo
				usuario.setFoto(nombreArchivo); // Asigna el nombre de la imagen al usuario
			}

			usuarioService.registrarUsuario(usuario); // Guarda el usuario en la base de datos

			redirectAttributes.addFlashAttribute("registroExitoso", true); // Indica que el registro fue exitoso
			return "redirect:/usuario/sesion"; // Redirige a la página de sesión

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("registroError", "Error al registrar usuario: " + e.getMessage());// muestra
																													// errores
			return "redirect:/usuario/sesion"; // Redirige a la página de sesión en caso de error
		}
	}

	// Maneja la solicitud GET para cerrar sesión
	@GetMapping("/logout")
	public String logout(HttpSession session) { // Recibe la sesión HTTP actual
		session.invalidate(); // Invalida y elimina la sesión del usuario
		return "redirect:/usuario/home"; // Redirige a la página de inicio
	}
}