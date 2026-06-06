public abstract class ContaBancaria implements Bloqueavel {

    protected String numero;
    protected String titular;
    protected double saldo;
    protected boolean ativa;

    public ContaBancaria(String numero, String titular, double saldo) {

        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular não pode ser nulo ou vazio.");
        }

        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.ativa = true;
    }

    // Método abstrato (cada conta calcula de um jeito)
    public abstract double calcularRendimento();

    // Depositar dinheiro
    public void depositar(double valor) throws OperacaoInvalidaException {

        if (!ativa) {
            throw new OperacaoInvalidaException(
                    "Não é possível depositar em uma conta bloqueada."
            );
        }

        if (valor <= 0) {
            throw new IllegalArgumentException(
                    "O valor do depósito deve ser maior que zero."
            );
        }

        saldo += valor;
    }

    // Sacar dinheiro
    public void sacar(double valor) throws OperacaoInvalidaException {

        if (!ativa) {
            throw new OperacaoInvalidaException(
                    "Não é possível sacar de uma conta bloqueada."
            );
        }

        if (valor <= 0) {
            throw new IllegalArgumentException(
                    "O valor do saque deve ser maior que zero."
            );
        }

        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente para realizar o saque."
            );
        }

        saldo -= valor;
    }

    // Implementação da interface Bloqueavel
    @Override
    public void bloquear() {
        ativa = false;
    }

    @Override
    public void desbloquear() {
        ativa = true;
    }

    @Override
    public boolean isAtiva() {
        return ativa;
    }

    // Getters
    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // Exibição
    @Override
    public String toString() {
        return "ContaBancaria{" +
                "numero='" + numero + '\'' +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                ", ativa=" + ativa +
                '}';
    }
}