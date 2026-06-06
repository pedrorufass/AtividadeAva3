public class ContaPoupanca extends ContaBancaria implements Tributavel {

    private double taxaRendimento;

    public ContaPoupanca(String numero, String titular, double saldo) {
        super(numero, titular, saldo);
        this.taxaRendimento = 0.005;
    }

    @Override
    public double calcularRendimento() {
        return saldo * taxaRendimento;
    }

    @Override
    public double calcularImposto() {
        return calcularRendimento() * 0.225;
    }
}