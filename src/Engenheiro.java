public class Engenheiro extends Funcionario {

    private String crea;

    public Engenheiro(){}

    @Override
    public double calculoSalario(double valor) {
        return 5350;
    }

    public Engenheiro(String nome, double salario, String rg, String crea) {
        super(nome, salario, rg);
        this.crea = crea;
    }

    public Engenheiro(String crea) {
        this.crea = crea;
    }

    public String getCrea() {
        return crea;
    }

    public void setCrea(String crea) {
        this.crea = crea;
    }
}
