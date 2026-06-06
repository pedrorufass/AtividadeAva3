public class ContaSalario extends ContaBancaria {

    private int saquesRealizados;

    public ContaSalario(String numero, String titular, double saldo) {
        super(numero, titular, saldo);
        this.saquesRealizados = 0;
    }

    @Override
    public double calcularRendimento() {
        return 0;
    }

    @Override
    public void sacar(double valor) throws OperacaoInvalidaException {

        if (saquesRealizados >= 1) {
            throw new IllegalArgumentException(
                    "A conta salário permite apenas um saque por mês."
            );
        }

        super.sacar(valor);

        saquesRealizados++;
    }
}