package veiculo;

public class Main {

    public static void main(String[] args){

        Veiculo vec = new Veiculo("H2","Kawasaki",200);
        Carro car = new Carro("RX7","Mazda",135);



        car.iniciar();
        vec.iniciar();
    }
}
