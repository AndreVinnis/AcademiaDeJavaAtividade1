package atividade7;

public class Casa {

    private Pessoa dono;
    private int quantComodos;
    private int metroQuadrados;
    private double preco;
    private String segredoDaChave;

    public Casa() {
    }

    public Casa(Pessoa dono, int metroQuadrados, double preco, int quantComodos) {
        this.dono = dono;
        this.metroQuadrados = metroQuadrados;
        this.preco = preco;
        this.quantComodos = quantComodos;
        segredoDaChave = "simbolizaUmHash";
    }

    public Pessoa getDono() {
        return dono;
    }

    public void setDono(Pessoa dono) {
        this.dono = dono;
    }

    public int getMetroQuadrados() {
        return metroQuadrados;
    }

    public void setMetroQuadrados(int metroQuadrados) {
        this.metroQuadrados = metroQuadrados;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantComodos() {
        return quantComodos;
    }

    public void setQuantComodos(int quantComodos) {
        this.quantComodos = quantComodos;
    }

    public String getSegredoDaChave() {
        return segredoDaChave;
    }

    public void setSegredoDaChave(String segredoDaChave) {
        this.segredoDaChave = segredoDaChave;
    }

    public boolean abrirPorta(String chave){
        return segredoDaChave.equals(chave);
    }
}
