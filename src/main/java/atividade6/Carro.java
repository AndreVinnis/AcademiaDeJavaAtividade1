package atividade6;

public class Carro {

    private String marca;
    private String codigoCor;
    private double preco;
    private boolean ligado;
    private boolean emMovimento;

    public Carro() {
    }

    public Carro(String codigoCor, String marca, double preco) {
        this.codigoCor = codigoCor;
        this.marca = marca;
        this.preco = preco;
        this.ligado = false;
        this.emMovimento = false;
    }

    public String getCodigoCor() {
        return codigoCor;
    }

    public void setCodigoCor(String codigoCor) {
        this.codigoCor = codigoCor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void ligar(){
        if(!ligado){
            ligado = true;
            System.out.println("Carro ligado");
        }
        System.out.println("O carro já está ligado");
    }

    public void desligar(){
        if(!emMovimento){
            ligado = false;
            System.out.println("Carro desligado");
        }
        else{
            System.out.println("Não é possível desligar o carro em movimento!");
        }
    }

    public void movimentar(){
        if(ligado){
            emMovimento = true;
            System.out.println("Carro em movimento");
        }
        else{
            System.out.println("O carro está desligado");
        }
    }

    public void parar(){
        emMovimento = false;
        System.out.println("Carro parado");
    }

    public void buzinar(){
        if(emMovimento){
            System.out.println("Bib bib");
        }
        else{
            System.out.println("O carro só pode buzinar se estiver em movimento");
        }
    }
}
