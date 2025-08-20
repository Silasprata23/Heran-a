package veiculo;

public class Veiculo {

    private String nome;
    private String marca;
    private int hp;

    public Veiculo(String nome, String marca, int hp) {
        this.nome = nome;
        this.marca = marca;
        this.hp = hp;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void iniciar() {
        System.out.println("Veiculo está iniciando...");
    }
}
