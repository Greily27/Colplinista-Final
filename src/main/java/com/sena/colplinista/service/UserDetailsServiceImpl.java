package com.sena.colplinista.service;

import com.sena.colplinista.model.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	private static final Logger log = LoggerFactory.getLogger(UserDetailsServiceImpl.class);

	@Autowired
	private IUsuarioService usuarioService;

	@Override
	public UserDetails loadUserByUsername(String documento) throws UsernameNotFoundException {
		log.info("Intentando autenticar usuario con documento: {}", documento);

		Optional<Usuario> usuarioOpt = usuarioService.findByDocumento(documento);

		if (usuarioOpt.isEmpty()) {
			log.warn("Usuario no encontrado: {}", documento);
			throw new UsernameNotFoundException("Usuario no encontrado con documento: " + documento);
		}

		Usuario usuario = usuarioOpt.get();

		//Verificar si el usuario está activo
		if (usuario.getEstado() != Usuario.EstadoUsuario.ACTIVO) {
			log.warn("Usuario inactivo: {}", documento);
			throw new UsernameNotFoundException("Usuario inactivo");
		}

		//Crear las autoridades (roles)
		List<GrantedAuthority> authorities = new ArrayList<>();

		if (usuario.getRol() != null && usuario.getRol().getTipoRol() != null) {
			String role = "ROLE_" + usuario.getRol().getTipoRol().toUpperCase();
			authorities.add(new SimpleGrantedAuthority(role));
			log.info("Rol asignado: {}", role);
		} else {
			authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
			log.warn("Usuario sin rol, se asigna ROLE_USER por defecto");
		}

		//Construir el objeto UserDetails que usa Spring Security
		return User.builder().username(usuario.getDocumento()).password(usuario.getPassword()) // ya cifrada con BCrypt
				.authorities(authorities).accountExpired(false).accountLocked(false).credentialsExpired(false)
				.disabled(false).build();
	}
}
