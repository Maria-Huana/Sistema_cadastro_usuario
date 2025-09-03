import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {
        List<Usuarios> usuariosList = new ArrayList<>();


        int sair = 0;
        Scanner leia = new Scanner(System.in);
        int opcao = 0;

        /*
        exibir um menu com 3 opções
        1- cadastrar usuario **
        2- listar usuario
        3- finalizar codigo
        4- buscar usuario pelo nome
            se não selecionado o 3 sair  continua o jogo

            criar classe usuario **
            criar lista para armazenar os usuarios a serem cadastrados
            criar o loop do sistema para cadastrar usuario **
        */

        while(sair == 0){
            System.out.println(" \n *** MENU *** \n");
            System.out.println(" 1 - cadastrar usuario \n");
            System.out.println(" 2 - listar usuario \n");
            System.out.println(" 3 - buscar usuario \n");
            System.out.println(" 4-  sair \n");
            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao){
                case 1 :
                    System.out.println("Quantos Usuarios deseja cadastrar ? \n ");
                   int qtdUsuarios = leia.nextInt();
                   leia.nextLine();
                   for(int i = 0; i < qtdUsuarios; i++){
                      System.out.println("Digite o nome do usuario \n");
                      String nomeDoUsuario = leia.nextLine();
                      System.out.println("Digite a idade do usuario \n");
                      int idadeDoUsuario = leia.nextInt();
                      leia.nextLine();

                      Usuarios usuario = new Usuarios(nomeDoUsuario, idadeDoUsuario);

                      usuariosList.add(usuario);

                   }
                   break;
                   case 2 :
                       System.out.println("Lista de usuario \n");
                       for (Usuarios usuario : usuariosList) {
                           System.out.println(usuario.usuarioCadastrado());
                       }

                   break;

                   case 3 :
                       String busca = leia.nextLine();
                      //implementar a busca por nome
                      /*
                        pegar a lista de usuarios
                        percorrer ela verificando quem tem o mesmo nome
                        1- ler o nome a ser pesquisado
                        2- abrir a lista e filtrar os nomes
                        3- retornar o usuario cadastrado
                       */

                      for (Usuarios usuario : usuariosList) {

                           if(usuario.getName().equals(busca)){
                               //System.out.println("usuario encontrado \n");
                               System.out.println(usuario.usuarioCadastrado());
                           }

                       }

                   break;

                   case 4 :
                    sair = 3;
                    break;
            }

        }
    }
}