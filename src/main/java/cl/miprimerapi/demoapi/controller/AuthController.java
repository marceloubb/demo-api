package cl.miprimerapi.demoapi.controller;

import cl.miprimerapi.demoapi.dto.LoginRequestDTO;
import cl.miprimerapi.demoapi.dto.LoginResponseDTO;
import cl.miprimerapi.demoapi.model.Usuario;
import cl.miprimerapi.demoapi.repository.UsuarioRepository;
import cl.miprimerapi.demoapi.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {

        // 1️⃣ Buscar usuario
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Usuario no existe")
                );

        // 2️⃣ Validar password
        if (!passwordEncoder.matches(
                request.getPassword(),
                usuario.getPassword()
        )) {
            throw new RuntimeException("Credenciales incorrectas");
        }

        // 3️⃣ Generar token
        String token = jwtUtil.generarToken(
                usuario.getUsername(),
                usuario.getRol().name()
        );


        // 4️⃣ Responder
        return ResponseEntity.ok(
                new LoginResponseDTO(token)
        );
    }
}
