//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Farmaceutico farmaceutico = new Farmaceutico();
        IO.println(farmaceutico.calculoSalario(7000));

        Engenheiro engenheiro = new Engenheiro();
        IO.println(engenheiro.calculoSalario(7000));

    }
}