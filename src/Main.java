public class Main {
    public static void main(String[] args) {
        Cliente darieldon = new Cliente();
        darieldon.setNome("Darieldon");

        Cliente rebeca = new Cliente();
        rebeca.setNome("Rebeca");

        Conta cc = new ContaCorrente(rebeca);
        cc.depositar(100);
        Conta poupanca = new ContaPoupanca(darieldon);
        cc.transferir(10, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        Banco banco = new Banco("Bradesco");
        banco.adicionarConta(cc);
        banco.adicionarConta(poupanca);

        banco.imprimirContas();
    }
}
