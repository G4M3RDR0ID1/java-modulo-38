package service;

import model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioService {

    public void inserirUsuario(Connection connection, Usuario usuario){

        String sql = "INSERT INTO pessoas(nome, email) VALUES (?, ?)";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, usuario.getNome());
            preparedStatement.setString(2, usuario.getEmail());

            int linhas = preparedStatement.executeUpdate();

            if(linhas > 0){
                System.out.println("Usuario inserido no banco de dados");
            } else {
                System.out.println("Usuario não inserido no banco de dados");
            }

        } catch (SQLException e){
            System.out.println("Erro ao inserir usuario");
            e.printStackTrace();
        }

    }

    public void deletarUsuario(Connection connection, String nome){

        String sql = "DELETE FROM pessoas WHERE nome = ?";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, nome);

            int linhas = preparedStatement.executeUpdate();

            if(linhas > 0){
                System.out.println("Usuario Deletado do banco de dados");
            } else {
                System.out.println("Usuario não foi deletado do banco de dados");
            }

        } catch (SQLException e){
            System.out.println("Erro ao deletar usuario");
            e.printStackTrace();
        }

    }

    public void atualizarEmailPorUsuario(Connection connection, String email, String nome){

        String sql = "UPDATE pessoas SET email = ? WHERE nome = ?";

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, email);
            preparedStatement.setString(2, nome);

            int linhas = preparedStatement.executeUpdate();

            if(linhas > 0){
                System.out.println("Alteraçao de email realizada no banco de dados");
            } else {
                System.out.println("Não foi possivel alterar o email no banco de dados");
            }

        } catch (SQLException e){
            System.out.println("Erro ao alterar email");
            e.printStackTrace();
        }

    }

    public void exibirUsuariosDoBD(Connection connection){

        String sql = """ 
                SELECT p.id,
                       p.nome,
                       p.email
                FROM pessoas p
                """;

        try(PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                System.out.printf("ID: %d - Nome: %s - Email: %s %n", id, nome, email);
            }
        } catch (SQLException e){
            System.out.println("Erro ao buscar usuario no banco de dados");
            e.printStackTrace();
        }

    }

}
