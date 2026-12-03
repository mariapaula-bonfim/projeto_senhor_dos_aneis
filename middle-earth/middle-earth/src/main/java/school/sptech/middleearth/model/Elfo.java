package school.sptech.middleearth.model;

public class Elfo extends Personagem {

    private int habilidadeArco; // de 1 a 10
    private String reinoOrigem;
    private boolean imortal;

    public Elfo(int id, String nome, int idade, String descricao, String titulo,
                Raca raca, Localidade localidadeOrigem,
                int habilidadeArco, String reinoOrigem, boolean imortal) {
        super(id, nome, idade, descricao, titulo, raca, localidadeOrigem);
        this.habilidadeArco = habilidadeArco;
        this.reinoOrigem = reinoOrigem;
        this.imortal = imortal;
    }

    public int getHabilidadeArco() {
        return habilidadeArco;
    }

    public void setHabilidadeArco(int habilidadeArco) {
        this.habilidadeArco = habilidadeArco;
    }

    public String getReinoOrigem() {
        return reinoOrigem;
    }

    public void setReinoOrigem(String reinoOrigem) {
        this.reinoOrigem = reinoOrigem;
    }

    public boolean isImortal() {
        return imortal;
    }

    public void setImortal(boolean imortal) {
        this.imortal = imortal;
    }

    @Override
    public String getTipo() {
        return "Elfo";
    }

    @Override
    public String exibirDetalhes() {
        return "Habilidade com arco: " + habilidadeArco + "/10"
                + " | Reino: " + reinoOrigem
                + " | Imortal: " + (imortal ? "Sim" : "Não");
    }
}
