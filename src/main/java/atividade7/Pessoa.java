package atividade7;

public class Pessoa {

    private String nome;
    private int idade;
    private Carro carro;
    private Casa casa;
    private String chaveDaCasa = "simbolizaUmHash";

    public Pessoa() {
    }

    public Pessoa(String nome, int idade, Casa casa, Carro carro) {
        this.nome = nome;
        this.idade = idade;
        this.casa = casa;
        this.carro = carro;
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public Casa getCasa() {
        return casa;
    }

    public void setCasa(Casa casa) {
        this.casa = casa;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getChaveDaCasa() {
        return chaveDaCasa;
    }

    public void setChaveDaCasa(String chaveDaCasa) {
        this.chaveDaCasa = chaveDaCasa;
    }

    public void dirigir(){
        System.out.println("Vou andar um pouco no meu carrão!");
        carro.ligar();
        carro.movimentar();
        carro.buzinar();
        carro.parar();
        carro.desligar();
    }

    public void entrarEmCasa(){
        if(casa.abrirPorta(chaveDaCasa)){
            System.out.println("Bem-vindo!");
        }
        else{
            System.out.println("Acesso negado!");
        }
    }
}
