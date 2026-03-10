package com.aluracursos.forohub.infra.security;

import com.aluracursos.forohub.domain.usuario.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println("--- INICIANDO FILTRO DE SEGURIDAD ---");
        var authHeader = request.getHeader("Authorization");
        System.out.println("Header Authorization: " + authHeader);

        if (authHeader != null) {
            var token = authHeader.replace("Bearer ", "");
            System.out.println("Token limpio: " + token);

            try {
                var nombreUsuario = tokenService.getSubject(token);
                System.out.println("Usuario extraído del token: " + nombreUsuario);

                if (nombreUsuario != null) {
                    var usuario = usuarioRepository.findByLogin(nombreUsuario);
                    System.out.println("Usuario encontrado en BD: " + usuario);

                    var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    System.out.println("¡Autenticación forzada exitosamente!");
                }
            } catch (Exception e) {
                System.out.println("Error procesando el token: " + e.getMessage());
            }
        } else {
            System.out.println("No se envió header Authorization o está nulo");
        }

        filterChain.doFilter(request, response);
    }
}