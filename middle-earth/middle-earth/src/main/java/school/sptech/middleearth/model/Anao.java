package school.sptech.middleearth.model;

public class Anao extends Personagem {

    private String tipoArma;
    private String reinoOrigem;
    private int nivelResistencia; // de 1 a 10

    public Anao(int id, String nome, int idade, String descricao, String titulo,
                Raca raca, Localidade localidadeOrigem,
                String tipoArma, String reinoOrigem, int nivelResistencia) {
        super(id, nome, idade, descricao, titulo, raca, localidadeOrigem);
        this.tipoArma = tipoArma;
        this.reinoOrigem = reinoOrigem;
        this.nivelResistencia = nivelResistencia;
    }

    public String getTipoArma() {
        return tipoArma;
    }

    public void setTipoArma(String tipoArma) {
        this.tipoArma = tipoArma;
    }

    public String getReinoOrigem() {
        return reinoOrigem;
    }

    public void setReinoOrigem(String reinoOrigem) {
        this.reinoOrigem = reinoOrigem;
    }

    public int getNivelResistencia() {
        return nivelResistencia;
    }

    public void setNivelResistencia(int nivelResistencia) {
        this.nivelResistencia = nivelResistencia;
    }

    @Override
    public String getTipo() {
        return "Anão";
    }

    @Override
    public String exibirDetalhes() {
        return "Arma: " + tipoArma
                + " | Reino: " + reinoOrigem
                + " | Resistência: " + nivelResistencia + "/10";
    }
}
