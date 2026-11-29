public class Contas {

    private String contaPagar;
    private double valorPagar;

    public Contas(String contaPagar, double valorPagar){
        this.contaPagar = contaPagar;
        this.valorPagar = valorPagar;
    }

    public String getContaPagar() {
        return contaPagar;
    }

    public void setContaPagar(String contaPagar) {
        this.contaPagar = contaPagar;
    }

    public double getValorPagar() {
        return valorPagar;
    }

    public void setValorPagar(double valorPagar) {
        this.valorPagar = valorPagar;
    }

}