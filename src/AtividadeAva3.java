import java.util.ArrayList;
import java.util.List;

public class AtividadeAva3 {

    public static void main(String[] args) {

        // Criando as contas
        ContaCorrente cc = new ContaCorrente(
                "001",
                "Pedro Rufino",
                2000
        );

        ContaPoupanca cp = new ContaPoupanca(
                "002",
                "João",
                3000
        );

        ContaSalario cs = new ContaSalario(
                "003",
                "Heloisa",
                1500
        );

        // Lista de contas (Polimorfismo)
        List<ContaBancaria> contas = new ArrayList<>();

        contas.add(cc);
        contas.add(cp);
        contas.add(cs);

        System.out.println("===== POLIMORFISMO =====");

        for (ContaBancaria conta : contas) {

            System.out.println("Titular: "
                    + conta.getTitular());

            System.out.println("Saldo: R$ "
                    + conta.getSaldo());

            System.out.println("Rendimento: R$ "
                    + conta.calcularRendimento());

            System.out.println("------------------------");
        }

        System.out.println("\n===== TESTE DE IMPOSTOS =====");

        System.out.println(
                "Imposto Conta Corrente: R$ "
                + cc.calcularImposto());

        System.out.println(
                "Imposto Conta Poupança: R$ "
                + cp.calcularImposto());

        System.out.println("\n===== TESTE DE EXCEÇÕES =====");

        // Teste da SaldoInsuficienteException
        try {

            cc.sacar(5000);

        } catch (SaldoInsuficienteException e) {

            System.out.println(
                    "SaldoInsuficienteException: "
                    + e.getMessage());

        } catch (OperacaoInvalidaException e) {

            System.out.println(
                    "OperacaoInvalidaException: "
                    + e.getMessage());
        }

        // Teste da OperacaoInvalidaException
        try {

            cp.bloquear();

            cp.depositar(100);

        } catch (OperacaoInvalidaException e) {

            System.out.println(
                    "OperacaoInvalidaException: "
                    + e.getMessage());
        }

        System.out.println("\n===== TESTE CONTA SALÁRIO =====");

        try {

            cs.sacar(100);

            System.out.println(
                    "Primeiro saque realizado com sucesso.");

            cs.sacar(100);

        } catch (Exception e) {

            System.out.println(
                    "Erro: " + e.getMessage());
        }

    }
}