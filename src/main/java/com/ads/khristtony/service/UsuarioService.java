package com.ads.khristtony.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ads.khristtony.dto.UsuarioDTO;
import com.ads.khristtony.entity.Usuario;
import com.ads.khristtony.repository.UsuarioRepository;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    // CREATE - Criar usuário
    public UsuarioDTO criarUsuario(UsuarioDTO usuarioDTO) {
        if (usuarioRepository.existsByEmail(usuarioDTO.getEmail())) {
            throw new RuntimeException("Email já cadastrado: " + usuarioDTO.getEmail());
        }
        
        Usuario usuario = new Usuario();
        usuario.setNome(usuarioDTO.getNome());
        usuario.setEmail(usuarioDTO.getEmail());
        usuario.setSenha(usuarioDTO.getSenha());
        usuario.setTelefone(usuarioDTO.getTelefone());
        
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        return converterParaDTO(usuarioSalvo);
    }
    
    // READ - Listar todos os usuários
    public List<UsuarioDTO> listarTodosUsuarios() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        return usuarios.stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
    
    // READ - Buscar usuário por ID
    public UsuarioDTO buscarUsuarioPorId(Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        if (usuario.isPresent()) {
            return converterParaDTO(usuario.get());
        }
        throw new RuntimeException("Usuário não encontrado com ID: " + id);
    }
    
    // READ - Buscar usuário por email
    public UsuarioDTO buscarUsuarioPorEmail(String email) {
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        if (usuario.isPresent()) {
            return converterParaDTO(usuario.get());
        }
        throw new RuntimeException("Usuário não encontrado com email: " + email);
    }
    
    // READ - Buscar usuários por nome
    public List<UsuarioDTO> buscarUsuariosPorNome(String nome) {
        Optional<Usuario> usuario = usuarioRepository.findByNomeContainingIgnoreCase(nome);
        if (usuario.isPresent()) {
            return List.of(converterParaDTO(usuario.get()));
        }
        return List.of();
    }
    
    // UPDATE - Atualizar usuário
    public UsuarioDTO atualizarUsuario(Long id, UsuarioDTO usuarioDTO) {
        Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);
        if (usuarioExistente.isPresent()) {
            Usuario usuario = usuarioExistente.get();
            
            // Verifica se o email já existe para outro usuário
            if (!usuario.getEmail().equals(usuarioDTO.getEmail()) && 
                usuarioRepository.existsByEmail(usuarioDTO.getEmail())) {
                throw new RuntimeException("Email já cadastrado: " + usuarioDTO.getEmail());
            }
            
            usuario.setNome(usuarioDTO.getNome());
            usuario.setEmail(usuarioDTO.getEmail());
            if (usuarioDTO.getSenha() != null && !usuarioDTO.getSenha().isEmpty()) {
                usuario.setSenha(usuarioDTO.getSenha());
            }
            usuario.setTelefone(usuarioDTO.getTelefone());
            
            Usuario usuarioAtualizado = usuarioRepository.save(usuario);
            return converterParaDTO(usuarioAtualizado);
        }
        throw new RuntimeException("Usuário não encontrado com ID: " + id);
    }
    
    // DELETE - Excluir usuário
    public void excluirUsuario(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
        } else {
            throw new RuntimeException("Usuário não encontrado com ID: " + id);
        }
    }
    
    // Método auxiliar para converter Entity para DTO
    private UsuarioDTO converterParaDTO(Usuario usuario) {
        return new UsuarioDTO(
            usuario.getId(),
            usuario.getNome(),
            usuario.getEmail(),
            usuario.getSenha(),
            usuario.getTelefone()
        );
    }
}

