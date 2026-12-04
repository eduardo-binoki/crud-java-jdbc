package org.cadastro;

import java.util.List;

public class UsuarioService {

    private UsuarioRepository usuarioRepository = new UsuarioRepository();

    public void cadastrarUsuario(Usuario usuario) {

        usuarioRepository.cadastrarUsuario(usuario);
    }

    public List<Usuario> listarUsuarios() {

        return usuarioRepository.listarUsuarios();

    }

    public Usuario buscarUsuarioPorId(int id) {

        return usuarioRepository.buscarUsuarioPorId(id);

    }

    public void alterarUsuario(Usuario usuario, int id) {

        usuarioRepository.alterarUsuario(usuario,id);
    }

    public void excluirUsuario(int id) {

        usuarioRepository.excluirUsuario(id);

    }
}
