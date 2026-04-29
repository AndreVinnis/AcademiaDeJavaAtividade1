package atividade6;

public class CarroPrincipal {

    public static void main(String[] args) {
        Carro carro = new Carro("Honda", "#FF2800", 266.500);

        carro.ligar();
        carro.movimentar();
        carro.buzinar();
        carro.parar();
        carro.desligar();
    }
}
