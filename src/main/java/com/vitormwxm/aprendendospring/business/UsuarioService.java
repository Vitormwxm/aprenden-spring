package com.vitormwxm.aprendendospring.business;


import com.vitormwxm.aprendendospring.infraestructure.entity.Usuario;
import com.vitormwxm.aprendendospring.infraestructure.exceptions.ConflictException;
import com.vitormwxm.aprendendospring.infraestructure.exceptions.ResourceNotFoundException;
import com.vitormwxm.aprendendospring.infraestructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public Usuario salvaUsuario(Usuario usuario) {
        try {
            boolean existEmail = verificaEmailExistente(usuario.getEmail());

            // Encriptando nosso usupariocom passwordEncoder do spring security
            usuario.setSenha(passwordEncoder.encode(usuario.getPassword()));
            if (existEmail) {
                throw new ConflictException("Email já cadastrado " + usuario.getEmail());
            }

            return usuarioRepository.save(usuario);
        } catch (ConflictException e) {
            throw new ConflictException("Email já cadastrado " + e.getCause());
        }
    }

    public boolean verificaEmailExistente(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public Usuario buscaUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Email não encontrado " + email));
    }

    public void deleteUsuarioPorEmail(String email) {
        usuarioRepository.deleteByEmail(email);
    }
}
