
import java.util.ArrayList;
import java.util.Scanner;

public class Financas {

    public static Scanner scan = new Scanner(System.in);
    public static ArrayList<Usuario> usuarios = new ArrayList<>();
    public static

    public static void main(String[] args) {
        cadastroUsuario();
        listaUsuarios();
    }

    public static void casdastraContaDespesa(){
        System.out.printf("CPF do usuario");
        String cpf = scan.nextLine();
        Usuario u = buscarUsuario(cpf);



    }

    public static void cadastroDeFinancas(){

        System.out.println("======(Valor de gasto do mes)======");
        System.out.println("Digite seu CPF :");
        String cpf = scan.nextLine();
        Usuario u = buscarUsuario(cpf);
        System.out.printf("%n Ola %s", u.getNameUser());
        System.out.println("Qual valor do Saldo esse mes:");
        double valoSaldo = scan.nextDouble();
        scan.nextLine();
        u.setSaldoUser(valoSaldo);
        System.out.println("Saldo Atual Atualizao com Sucesso!");
    }
    
    public static void alterarAndExluirCadastro(){
        System.out.println("==========(Deseja alterar ou excluir cadastro)==========");
        System.out.println(" Opcao ( 1 ) Alterar cadastro usuario");
        System.out.println(" Opacao ( 2 ) Excluir usuario");
        int op = scan.nextInt();
        scan.nextLine();
        if (op == 2) {
            System.out.println("Digite CPF do usuario:");
            String userCPF = scan.nextLine();

            Usuario u = buscarUsuario(userCPF);
            if(u == null){
                System.out.println("Usuario nao econtrado!");
            }
            else{
                usuarios.remove(u);
            }
        }
        else if(op == 1){
            System.out.println("Digite CPF do usuario:");
            String userCPF = scan.nextLine();
            Usuario u = buscarUsuario(userCPF);
            u.exibirDados();
            System.out.println("Altere o Nome:");
            String nomeNovoUser = scan.nextLine();

            u.setNameUser(nomeNovoUser);

            System.out.println("Altere o CPF:");
            String cpfNovo = scan.nextLine();

            u.setCpfUser(cpfNovo);

            System.out.println("Dados de Usuario alterado !");        
        }
        else{
            System.out.println("Escolha uma Opcao valida!");
            return;
        }
    }


    public static void  listaUsuarios(){
        if(usuarios.size()==0){
            System.out.println("Sem usuarios cadastrados!");
            return;
        }
        for(Usuario u : usuarios){
            u.exibirDados();
        }

    }


    public static Usuario buscarUsuario(String cpf){
        for(Usuario u : usuarios){
            
            if(u.getCpfUser().equalsIgnoreCase(cpf)){
                return u;
            }
        }
        return null;
    }

    public static void cadastroUsuario(){
        System.out.println("====================(Cadastro de Usuarios)====================");
        System.out.println("Nome de Usuario:");
        String nome = scan.nextLine();

        System.out.println("CPF de Usuario:");
        String cpf = scan.nextLine();
        if(cpf.length() != 11){
            System.out.println("CPF deve conter 11 digitos!");
            return;
        }

        for(Usuario u : usuarios){
            u.getCpfUser().equalsIgnoreCase(cpf);
            System.out.println("Usuario ja cadastrado!");
            return;
        }

        Usuario usuario = new Usuario(nome, cpf);
        usuarios.add(usuario);

        System.out.println("Usuario Adicionado!");
    }

}
