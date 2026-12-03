package school.sptech.middleearth.model;

public class Humano extends Personagem {

    private String linhagem;
    private String reino;
    private int habilidadeCombate; // de 1 a 10

    public Humano(int id, String nome, int idade, String descricao, String titulo,
                  Raca raca, Localidade localidadeOrigem,
                  String linhagem, String reino, int habilidadeCombate) {
        super(id, nome, idade, descricao, titulo, raca, localidadeOrigem);
        this.linhagem = linhagem;
        this.reino = reino;
        this.habilidadeCombate = habilidadeCombate;
    }

    public String getLinhagem() {
        return linhagem;
    }

    public void setLinhagem(String linhagem) {
        this.linhagem = linhagem;
    }

    public String getReino() {
        return reino;
    }

    public void setReino(String reino) {
        this.reino = reino;
    }

    public int getHabilidadeCombate() {
        return habilidadeCombate;
    }

    public void setHabilidadeCombate(int habilidadeCombate) {
        this.habilidadeCombate = habilidadeCombate;
    }

    @Override
    public String getTipo() {
        return "Humano";
    }

    @Override
    public String exibirDetalhes() {
        return "Linhagem: " + linhagem
                + " | Reino: " + reino
                + " | Habilidade de combate: " + habilidadeCombate + "/10";
    }
}
