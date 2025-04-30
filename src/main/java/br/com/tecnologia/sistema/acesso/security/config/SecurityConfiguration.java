package br.com.tecnologia.sistema.acesso.security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Autowired
    private SecurityFilter securityFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(req ->
                        req.requestMatchers(HttpMethod.POST, "/auth/**").permitAll()
                           .requestMatchers(HttpMethod.GET, "/empresa/**").permitAll()
                           .requestMatchers(HttpMethod.POST, "/home").permitAll()
                           .requestMatchers(HttpMethod.POST, "/imovel/**").permitAll()
                           .requestMatchers(HttpMethod.GET, "/imovel/**").permitAll()
                           .requestMatchers(HttpMethod.POST, "/usuario/**").permitAll()
                           .requestMatchers(HttpMethod.GET, "/usuario/**").permitAll().requestMatchers(HttpMethod.GET, "/areaLazer/getAllPorImvCodigo").permitAll()
                           .requestMatchers(HttpMethod.GET, "/proximidade/getAllPorImvCodigo").permitAll()
                           .requestMatchers(HttpMethod.GET, "/condominio/getAllPorImvCodigo").permitAll()
                           .requestMatchers(HttpMethod.GET, "/contato/getByUsrCodigo").permitAll()
                           .requestMatchers(HttpMethod.GET, "/imagens/**").permitAll()
                           .requestMatchers(HttpMethod.GET, "/email/esqueceuSenha/**").permitAll()
                           .requestMatchers(HttpMethod.POST, "/email/salvar").permitAll()
                           .requestMatchers(HttpMethod.POST, "/emailExterno/envia").permitAll()
                           .requestMatchers(HttpMethod.GET, "/tipoImovel/getAllPorImovelAtivo").permitAll()
                           .requestMatchers(HttpMethod.GET, "/negocio/getAllPorImovelAtivo").permitAll()
                           .requestMatchers(HttpMethod.GET, "/cidade/getAllPorEstCodigo/**").permitAll()
                           .requestMatchers(HttpMethod.GET, "/estado/getAllPorImovelAtivo").permitAll()
                           .requestMatchers(HttpMethod.GET, "/endereco/getAllPorCidCodigo/**").permitAll()
                           .requestMatchers(HttpMethod.GET, "/condominio/getAllPorEndCodigo/**").permitAll()
                           .requestMatchers(HttpMethod.GET, "/endereco/getAllPorImovelAtivo").permitAll()
                           .requestMatchers(HttpMethod.GET, "/condominio/getAllPorImovelAtivo").permitAll()
                           .requestMatchers(HttpMethod.POST, "/condominio/getAllPorEnderecos/**").permitAll()
                           .requestMatchers(HttpMethod.PUT, "/usuario/alterarSenha/**").permitAll()
                           .requestMatchers(HttpMethod.GET, "/situacao/getAll").permitAll()
                           .anyRequest().authenticated()
                )
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();

    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() { // ✅ Método que retorna CorsConfigurationSource
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of(
                "https://torresadvassociados.com.br",
                "https://casanovabrasil.com.br",
                "http://localhost:8080",
                "http://localhost:4200"
        ));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
