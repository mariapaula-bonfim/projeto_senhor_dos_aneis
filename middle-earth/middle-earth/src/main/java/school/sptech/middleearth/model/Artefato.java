package school.sptech.middleearth.model;

public class Artefato {

    private int id;
    private String nome;
    private String descricao;
    private String poder;
    private TipoArtefato tipoArtefato;
    private Personagem personagem; // pode ser null (artefato sem dono)

    public Artefato(int id, String nome, String descricao, String poder,
                    TipoArtefato tipoArtefato, Personagem personagem) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.poder = poder;
        this.tipoArtefato = tipoArtefato;
        this.personagem = personagem;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public TipoArtefato getTipoArtefato() {
        return tipoArtefato;
    }

    public void setTipoArtefato(TipoArtefato tipoArtefato) {
        this.tipoArtefato = tipoArtefato;
    }

    public Personagem getPersonagem() {
        return personagem;
    }

    public void setPersonagem(Personagem personagem) {
        this.personagem = personagem;
    }

    @Override
    public String toString() {
        String portador = (personagem == null) ? "Ninguém (sem portador)" : personagem.getNome();
        return "[" + id + "] " + nome + " (" + tipoArtefato + ")"
                + "\n    Poder: " + poder
                + "\n    Portador: " + portador
                + "\n    " + descricao;
    }
}
