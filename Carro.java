package veiculo;

public class Carro extends Veiculo {

    public Carro(String nome, String marca, int hp) {
        super(nome, marca, hp);
    }

    @Override
    public void iniciar(){
        System.out.println("Carro está iniciando...");
    }

}
