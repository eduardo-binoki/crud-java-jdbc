package org.cadastro;
import java.util.List;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        int opcao = -1;

        Scanner scanner = new Scanner(System.in);



        UsuarioService usuarioService = new UsuarioService();



    while (opcao!= 6){
       System.out.println("(1) Cadastrar: ");
       System.out.println("(2) Listar: ");
       System.out.println("(3) Buscar: ");
       System.out.println("(4) Alterar: ");
       System.out.println("(5) Deletar: ");
       System.out.println("(6) Sair: ");

       opcao = scanner.nextInt();
       scanner.nextLine();

       switch (opcao){

           case 1: {
               System.out.println("----- CADASTRAR USUÁRIO -----");

               System.out.println("Digite o email: ");
               String email = scanner.nextLine();

               System.out.println("Digite a senha: ");
               String senha = scanner.nextLine();

               Usuario usuario = new Usuario(0, email, senha);
               usuarioService.cadastrarUsuario(usuario);
               break;
           }
           case 2: {
               System.out.println("----- LISTAR TODOS OS USUÁRIOS -----");

               List<Usuario> usuarios = usuarioService.listarUsuarios();

               for (Usuario usuario : usuarios) {
                   System.out.println(usuario.getEmail());
                   System.out.println(usuario.getSenha());
               }
               break;
           }
           case 3: {
               System.out.println("----- BUSCAR USUÁRIO POR ID -----");

               int id = scanner.nextInt();
               scanner.nextLine();

               Usuario usuario = usuarioService.buscarUsuarioPorId(id);
               System.out.println("Email: " + usuario.getEmail());
               System.out.println("Senha: " + usuario.getSenha());
               break;
           }
           case 4: {
               System.out.println("----- ALTERAR DADOS DO USUÁRIO -----");

               System.out.println("Digite o ID do usuario: ");
               int id = scanner.nextInt();
               scanner.nextLine();

               System.out.println("Digite o novo email: ");
               String email = scanner.nextLine();

               System.out.println("Digite a nova senha: ");
               String senha = scanner.nextLine();

               Usuario usuario = new Usuario(id, email, senha);
               usuarioService.alterarUsuario(usuario,id);

               break;
           }
           case 5: {
               System.out.println("----- DELETAR O USUÁRIO -----");

               System.out.println("Digite o ID do usuario: ");

               int id = scanner.nextInt();
               scanner.nextLine();

               usuarioService.excluirUsuario(id);
               break;
           }
           case 6: {
               System.out.println("----- SAIR -----");
               break;
           }
           default:
               System.out.println("----- ESTÁ OPÇÃO ESTÁ INVÁLIDA -----");
               break;
       }


    }}}




