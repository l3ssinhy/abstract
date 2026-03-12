public class Farmaceutico extends Funcionario {

    private String crf;

    public Farmaceutico(){}

    @Override
    public double calculoSalario(double valor) {
        return 6000;
    }

    public Farmaceutico(String nome, double salario, String rg, String crf) {
        super(nome, salario, rg);
        this.crf = crf;
    }

    public Farmaceutico(String crf) {
        this.crf = crf;
    }

    public String getCrf() {
        return crf;
    }

    public void setCrf(String crf) {
        this.crf = crf;
    }
}
