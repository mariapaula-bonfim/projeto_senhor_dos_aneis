package school.sptech.middleearth.model;

/**
 * Classe abstrata base de todos os personagens da Terra-média.
 * Não é possível criar "new Personagem()": só as subclasses
 * (Elfo, Humano, Anao e Hobbit) podem ser instanciadas.
 */
public abstract class Personagem {

    private int id;
    private String nome;
    private int idade;
    private String descricao;
    private String titulo;
    private Raca raca;
    private Localidade localidadeOrigem;

    public Personagem(int id, String nome, int idade, String descricao, String titulo,
                      Raca raca, Localidade localidadeOrigem) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.descricao = descricao;
        this.titulo = titulo;
        this.raca = raca;
        this.localidadeOrigem = localidadeOrigem;
    }

    /** Cada subclasse informa o seu tipo (Elfo, Humano, Anão ou Hobbit). */
    public abstract String getTipo();

    /** Cada subclasse monta o texto com os seus atributos específicos. */
    public abstract String exibirDetalhes();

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

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Raca getRaca() {
        return raca;
    }

    public void setRaca(Raca raca) {
        this.raca = raca;
    }

    public Localidade getLocalidadeOrigem() {
        return localidadeOrigem;
    }

    public void setLocalidadeOrigem(Localidade localidadeOrigem) {
        this.localidadeOrigem = localidadeOrigem;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " - " + titulo + " (" + getTipo() + ")"
                + "\n    Raça: " + raca
                + " | Idade: " + idade
                + " | Origem: " + localidadeOrigem
                + "\n    " + descricao
                + "\n    " + exibirDetalhes();
    }
}
