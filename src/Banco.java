import java.util.ArrayList;
import java.util.List;

public class Banco {

    private final String nome;
    private final List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarConta(Conta conta){
        this.contas.add(conta);
    }

    public void imprimirContas(){
        System.out.println("\nBanco " + getNome());
        if(!contas.isEmpty()){
            for (Conta conta : contas){
                System.out.println("Titular: " + conta.getCliente());
                System.out.println("Agência: " + conta.getAgencia());
                System.out.println("Conta: " + conta.getNumero());
            }
        }
    }
}
