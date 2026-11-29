
import java.util.Scanner;

public class Main{

    public static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {

        int op = 0;

        do{

            System.out.println("=============(MENU)===============");
            System.out.println("==== ( 1 )Cadastro de Usuario ====");
            System.out.println("==== ( 2 )Listar Usuarios ========");
            System.out.println("==== ( 3 )Alterar/Ecluir Usuario =");
            System.out.println("==== ( 4 )Saldo e financas =======");
            System.out.println("==== ( 0 ) Sair ====");


            op = scan.nextInt();
            if(op<0 || op > 4){
                System.out.println("=========== Escolha Opcao disponivel ! ===========");
                return;
            }
            scan.nextLine();
            

            switch(op){
                case 1:
                    Financas.cadastroUsuario();
                    break;
                case 2:
                    Financas.listaUsuarios();
                    break;
                case 3:
                    Financas.alterarAndExluirCadastro();
                    break;
                case 4:
                    Financas.cadastroDeFinancas();
                    break;

            }
        } while (op != 0);
        
    }


}