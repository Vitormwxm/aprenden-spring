package com.vitormwxm.aprendendospring.controller;


import com.vitormwxm.aprendendospring.business.UsuarioService;
import com.vitormwxm.aprendendospring.controller.dto.UsuarioDTO;
import com.vitormwxm.aprendendospring.infraestructure.entity.Usuario;
import com.vitormwxm.aprendendospring.infraestructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")// informa a URI da nossa controller
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    // response entity é uma classe do java que faz com que um método retorne uma resposta HTTP
    // Os dados do usuario podem ser enviados via parâmetro, variável e corpo da requisição
    // No nosso caso como é uma controller vamos enviar via corpo da requisição
    @PostMapping
    public ResponseEntity<Usuario> salvaUsuario (@RequestBody Usuario usuario) {
        return ResponseEntity.ok(usuarioService.salvaUsuario(usuario));
    }


    @PostMapping("/login")
    public String login (@RequestBody UsuarioDTO usuarioDTO) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                usuarioDTO.getEmail(), usuarioDTO.getSenha()
        ));

        return jwtUtil.generateToken(authentication.getName());
    }

    @GetMapping
    public ResponseEntity<Usuario> buscaUsuario(@RequestParam("email") String email) {
        return ResponseEntity.ok(usuarioService.buscaUsuarioPorEmail(email));
    }

    @DeleteMapping("{email}")
    public ResponseEntity<Usuario> deletaUsuario(@PathVariable String email) {
        usuarioService.deleteUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }
}
