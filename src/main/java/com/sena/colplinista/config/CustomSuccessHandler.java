package com.sena.colplinista.config;

import com.sena.colplinista.model.Usuario;
import com.sena.colplinista.service.IUsuarioService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collection;
import java.util.Optional;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

	@Autowired
	private IUsuarioService usuarioService;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {

		String documento = authentication.getName();
		Optional<Usuario> optionalUsuario = usuarioService.findByDocumento(documento);

		if (optionalUsuario.isPresent()) {
			Usuario usuario = optionalUsuario.get();

			// Guardar el usuario autenticado en sesión
			HttpSession session = request.getSession();
			session.setAttribute("usuarioLogueado", usuario);

			// Determinar URL de redirección según el rol
			String redirectUrl = "/";
			Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

			for (GrantedAuthority authority : authorities) {
				String role = authority.getAuthority();

				switch (role) {
				case "ROLE_ADMIN":
					redirectUrl = "/admin/home";
					break;
				case "ROLE_DOCENTE":
					redirectUrl = "/docente";
					break;
				case "ROLE_DIRECTOR_CURSO":
					redirectUrl = "/director/home";
					break;
				case "ROLE_ESTUDIANTE":
					redirectUrl = "/estudiante";
					break;
				default:
					redirectUrl = "/";
					break;
				}
			}

			response.sendRedirect(redirectUrl);
		} else {
			// Si no encuentra el usuario (caso raro), redirige al login
			response.sendRedirect("/usuario/sesion?error=notfound");
		}
	}
}