package com.gtsasil.cadastro_usuario.business;

import org.springframework.stereotype.Service;

import com.gtsasil.cadastro_usuario.infrastructure.entitys.Usuario;
import com.gtsasil.cadastro_usuario.infrastructure.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void salvarUsuario(Usuario usuario) {
        usuarioRepository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {

        return usuarioRepository.findByEmail(email).orElseThrow(
            () -> new RuntimeException("E-mail não encontrado")
        );
    }

    public void deletarUsuarioPorEmail(String email) {
        usuarioRepository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorId(Integer id, Usuario usuario) {
        Usuario usuarioExistente = usuarioRepository.findById(id).orElseThrow(
            () -> new RuntimeException("Usuário não encontrado")
        );

        Usuario usuarioAtualizado = Usuario.builder()
        .email(usuario.getEmail() != null ? usuario.getEmail() : usuarioExistente.getEmail())
        .nome(usuario.getNome() != null ? usuario.getNome() : usuarioExistente.getNome())
        .id(usuarioExistente.getId())
        .build();

        usuarioRepository.saveAndFlush(usuarioAtualizado);
    }
}
