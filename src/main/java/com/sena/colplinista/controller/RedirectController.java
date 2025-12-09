package com.sena.colplinista.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.sena.colplinista.model.Usuario;
import com.sena.colplinista.service.IUsuarioService;

@Controller
public class RedirectController {

	@Autowired
	private IUsuarioService usuarioService; // <-- FALTABA ESTO

	@GetMapping("/redirect-by-role")
	public String redirectByRole(Authentication authentication) {
		if (authentication != null && authentication.isAuthenticated()) {

			for (GrantedAuthority authority : authentication.getAuthorities()) {
				String role = authority.getAuthority();

				switch (role) {
				case "ROLE_ADMIN":
					return "redirect:/admin/home";
				case "ROLE_DOCENTE":
					return "redirect:/docente";
				case "ROLE_DIRECTOR_CURSO":
					return "redirect:/director/home";
				case "ROLE_ESTUDIANTE":
					return "redirect:/estudiante";
				case "ROLE_USER":
					return "redirect:/home";
				}
			}
		}
		return "redirect:/";
	}

	// ===========================
	// PERFIL → VOLVER ATRÁS
	// ===========================
	@GetMapping("/perfil")
	public String volverSegunRol(Authentication auth) {

		// Obtener usuario desde la BD usando DOCUMENTO
		Optional<Usuario> userOpt = usuarioService.findByDocumento(auth.getName());

		if (userOpt.isEmpty()) {
			return "redirect:/usuario/sesion"; // fallback si algo sale mal
		}

		Usuario user = userOpt.get();

		int rol = user.getRol().getIdRol();

		switch (rol) {
		case 1:
			return "redirect:/admin/home";
		case 2:
			return "redirect:/docente";
		case 3:
			return "redirect:/estudiante";
		default:
			return "redirect:/usuario/sesion";
		}
	}

}