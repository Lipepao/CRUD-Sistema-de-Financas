public class Usuario {
    private String nameUser;
    private String cpfUser;
    private double saldoUser;
    private int id;

    public Usuario(String nameUser, String cpfUser){
        this.nameUser = nameUser;
        this.cpfUser = cpfUser;
        this.id = 0;
        this.saldoUser = 0;
    }

    public Usuario(String cpfUser, int id, String nameUser, double saldoUser) {
        this.cpfUser = cpfUser;
        this.id = id;
        this.nameUser = nameUser;
        this.saldoUser = saldoUser;
    }

    public String getNameUser() {
        return nameUser;
    }

    public void setNameUser(String nameUser) {
        this.nameUser = nameUser;
    }

    public double getSaldoUser() {
        return saldoUser;
    }

    public void setSaldoUser(double saldoUser) {
        this.saldoUser = saldoUser;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCpfUser() {
        return cpfUser;
    }

    public void setCpfUser(String cpfUser) {
        this.cpfUser = cpfUser;
    }
    
    public void exibirDados() {
        System.out.println("===============(Dados Usuario)===============");
        System.out.printf("%n Nome: %s", nameUser);
        System.out.printf("%n CPF : %s %n", cpfUser);
        System.out.printf("%n Saldo: %.2f %n", saldoUser);
        System.out.println("=============================================");
        
        
    }



    
}
