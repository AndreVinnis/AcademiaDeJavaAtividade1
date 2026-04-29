package atividade7;

public class Main {

    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Andre", 20, null, null);
        Casa casa = new Casa(pessoa, 40, 50000.00, 4);
        Carro carro = new Carro("Honda", "#FF2800", 266.500, pessoa);
        Arvore arvore = new Arvore("Macieira");
        pessoa.setCasa(casa);
        pessoa.setCarro(carro);

        pessoa.dirigir();
        pessoa.entrarEmCasa();
        arvore.colherOsFrutos(pessoa);
    }
}
