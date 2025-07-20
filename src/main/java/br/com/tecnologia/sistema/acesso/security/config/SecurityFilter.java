package br.com.tecnologia.sistema.acesso.security.config;

import br.com.tecnologia.sistema.acesso.repository.UsuarioRepository;
import br.com.tecnologia.sistema.acesso.security.token.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String path = request.getRequestURI();
        if (path.startsWith("/api/public/")) {
            filterChain.doFilter(request, response);
            return;
        }
        var token = this.recoverToken(request);
        if(token != null){
            var usrCodigo = tokenService.validateToken(token);
            if (usrCodigo == null || usrCodigo.isEmpty()) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"error\": \"Token inválido ou expirado\"}");
                return;
            }
            UserDetails user = null;
            try {
                if(usrCodigo.contains("@")){
                    user = usuarioRepository.getByUsuarioPorEmaEmail(usrCodigo);
                }else if(usrCodigo.length() == 11){
                    user = usuarioRepository.findByUsrCpf(usrCodigo);
                }else {
                    user = usuarioRepository.findByUsrCodigo(Long.valueOf(usrCodigo));
                }
            } catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"error\": \"Erro ao processar token\"}");
                return;
            }
            if(user != null) {
                var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        filterChain.doFilter(request, response);
    }

    private String recoverToken(HttpServletRequest request) {
        var authHeader = request.getHeader("Authorization");
        if(authHeader != null) {
            return authHeader.replace("Bearer ","");
        }
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if ("XAuthorization".equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }
}
