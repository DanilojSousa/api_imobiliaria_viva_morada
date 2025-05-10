package br.com.tecnologia.sistema.acesso.security.auth;

import br.com.tecnologia.sistema.acesso.security.DTO.AuthenticationRequest;
import br.com.tecnologia.sistema.acesso.security.DTO.AuthenticationResponse;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationService authenticationService;

    @PermitAll
    @PostMapping
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request) {
        return ResponseEntity.ok(authenticationService.authenticate(request));
    }
}
