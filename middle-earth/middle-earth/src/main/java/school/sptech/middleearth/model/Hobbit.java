package school.sptech.middleearth.model;

public class Hobbit extends Personagem {

    private String condadoOrigem;
    private int habilidadeFurtividade;  // de 1 a 10
    private int resistenciaAnel;        // de 1 a 10

    public Hobbit(int id, String nome, int idade, String descricao, String titulo,
                  Raca raca, Localidade localidadeOrigem,
                  String condadoOrigem, int habilidadeFurtividade, int resistenciaAnel) {
        super(id, nome, idade, descricao, titulo, raca, localidadeOrigem);
        this.condadoOrigem = condadoOrigem;
        this.habilidadeFurtividade = habilidadeFurtividade;
        this.resistenciaAnel = resistenciaAnel;
    }

    public String getCondadoOrigem() {
        return condadoOrigem;
    }

    public void setCondadoOrigem(String condadoOrigem) {
        this.condadoOrigem = condadoOrigem;
    }

    public int getHabilidadeFurtividade() {
        return habilidadeFurtividade;
    }

    public void setHabilidadeFurtividade(int habilidadeFurtividade) {
        this.habilidadeFurtividade = habilidadeFurtividade;
    }

    public int getResistenciaAnel() {
        return resistenciaAnel;
    }

    public void setResistenciaAnel(int resistenciaAnel) {
        this.resistenciaAnel = resistenciaAnel;
    }

    @Override
    public String getTipo() {
        return "Hobbit";
    }

    @Override
    public String exibirDetalhes() {
        return "Condado de origem: " + condadoOrigem
                + " | Furtividade: " + habilidadeFurtividade + "/10"
                + " | Resistência ao Anel: " + resistenciaAnel + "/10";
    }
}
