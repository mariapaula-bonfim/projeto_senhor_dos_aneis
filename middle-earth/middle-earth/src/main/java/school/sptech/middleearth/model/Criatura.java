package school.sptech.middleearth.model;

public class Criatura {

    private int id;
    private String nome;
    private String descricao;
    private int nivelPerigo;
    private TipoCriatura tipoCriatura;
    private Localidade localidade;

    public Criatura(int id, String nome, String descricao, int nivelPerigo,
                    TipoCriatura tipoCriatura, Localidade localidade) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.nivelPerigo = nivelPerigo;
        this.tipoCriatura = tipoCriatura;
        this.localidade = localidade;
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

    public int getNivelPerigo() {
        return nivelPerigo;
    }

    public void setNivelPerigo(int nivelPerigo) {
        this.nivelPerigo = nivelPerigo;
    }

    public TipoCriatura getTipoCriatura() {
        return tipoCriatura;
    }

    public void setTipoCriatura(TipoCriatura tipoCriatura) {
        this.tipoCriatura = tipoCriatura;
    }

    public Localidade getLocalidade() {
        return localidade;
    }

    public void setLocalidade(Localidade localidade) {
        this.localidade = localidade;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " (" + tipoCriatura + ")"
                + "\n    Perigo: " + nivelPerigo + "/10"
                + " | Habitat: " + localidade
                + "\n    " + descricao;
    }
}
