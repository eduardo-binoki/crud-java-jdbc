package org.cadastro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    private Conexao conexao = new Conexao();

    public void cadastrarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuario (email, senha) VALUES (?, ?)";

        try (Connection conn = conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, usuario.getEmail());
            stmt.setString(2, usuario.getSenha());

            stmt.executeUpdate();

            System.out.println("Usuário cadastrado com sucesso");
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    public List<Usuario> listarUsuarios() {

        ArrayList<Usuario> usuarios = new ArrayList<>();

        String sql = "SELECT* FROM usuarios";

        try (Connection conn = conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql))

             {
                 ResultSet resultado = stmt.executeQuery();
                 System.out.println("Listando todos os usuários");

                 while (resultado.next()) {

                     int id = resultado.getInt("id");
                     String email = resultado.getString("email");
                     String senha = resultado.getString("senha");

                     Usuario usuario = new Usuario(id, email, senha);

                     usuarios.add(usuario);
                 }

        }

        catch (SQLException e){
            e.printStackTrace();
        }
        return usuarios;

    }

    public Usuario buscarUsuarioPorId(int id) {

        String sql = "SELECT* FROM usuarios WHERE id = ?";

        try (Connection conn = conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql))

             {
                 stmt.setInt(1, id);
                 ResultSet resultado = stmt.executeQuery();
                 System.out.println("Usuário achado com sucesso");

                 if (resultado.next()) {

                     int idUsuario = resultado.getInt("id");
                     String email = resultado.getString("email");
                     String senha = resultado.getString("senha");

                     Usuario usuario = new Usuario(idUsuario, email, senha);

                     return usuario;
                 }


        }
        catch (SQLException e){
            e.printStackTrace();

        }
        throw new RuntimeException("Usuário não encontrado");
    }

    public void alterarUsuario(Usuario usuario, int id) {
        String sql = "UPDATE usuarios SET email = ?, senha = ? WHERE id = ?";

        try (Connection conn = conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql))
             {
                 stmt.setString(2, usuario.getEmail());
                 stmt.setString(3, usuario.getSenha());
                 stmt.setInt(1, usuario.getId());

            System.out.println("Usuário alterado com sucesso");
        }

        catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void excluirUsuario(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conn = conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1,id);
            stmt.executeUpdate();
            System.out.println("Usuário deletado com sucesso");
        }

        catch (SQLException e){
            e.printStackTrace();
        }
    }

}
