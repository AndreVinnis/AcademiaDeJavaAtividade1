package atividade7;

public class Arvore {

    private String especie;

    public Arvore() {
    }

    public Arvore(String especie) {
        this.especie = especie;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void colherOsFrutos(Pessoa pessoa){
        System.out.printf("%s está colhendo os frutos da árvore %s.\n", pessoa.getNome(), especie);
    }
}
