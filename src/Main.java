import configDataBase.DatabaseConfig;
import model.Usuario;
import service.UsuarioService;

public class Main {

    public static void main(String[] args) {

        try {
            UsuarioService usuarioService = new UsuarioService();

            //Criar usuario
            Usuario novoUsuario = new Usuario("Lucas", "lucas@outlook.com");
            usuarioService.inserirUsuario(DatabaseConfig.getConnection(), novoUsuario);
            usuarioService.inserirUsuario(DatabaseConfig.getConnection(), new Usuario("Joao", "joao@gmail.com"));

            //Deletar usuario
            usuarioService.deletarUsuario(DatabaseConfig.getConnection(), "Joao");

            //Atualizar email do usuario
            usuarioService.atualizarEmailPorUsuario(DatabaseConfig.getConnection(), "deucerto@hotmail.com", "Lucas");

            usuarioService.exibirUsuariosDoBD(DatabaseConfig.getConnection());

        }
        catch (Exception e){
            e.printStackTrace();
        }

    }

}