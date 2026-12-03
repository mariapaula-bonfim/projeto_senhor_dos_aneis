package school.sptech.middleearth.dao;

import school.sptech.middleearth.Conexao;
import school.sptech.middleearth.model.Anao;
import school.sptech.middleearth.model.Elfo;
import school.sptech.middleearth.model.Hobbit;
import school.sptech.middleearth.model.Humano;
import school.sptech.middleearth.model.Localidade;
import school.sptech.middleearth.model.Personagem;
import school.sptech.middleearth.model.Raca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PersonagemDAO {

    // Consulta única usada na listagem, na pesquisa e na busca por id.
    // Os LEFT JOIN trazem os dados da subclasse: a que vier preenchida indica o tipo do personagem.
    private static final String SQL_BASE =
            "SELECT p.id, p.nome, p.idade, p.descricao, p.titulo, "
            + "p.id_raca, r.nome AS raca_nome, r.descricao AS raca_descricao, "
            + "p.id_localidade_origem, l.nome AS localidade_nome, "
            + "e.id_personagem AS elfo_id, e.habilidade_arco, e.reino_origem AS elfo_reino, e.imortal, "
            + "h.id_personagem AS humano_id, h.linhagem, h.reino AS humano_reino, h.habilidade_combate, "
            + "a.id_personagem AS anao_id, a.tipo_arma, a.reino_origem AS anao_reino, a.nivel_resistencia, "
            + "b.id_personagem AS hobbit_id, b.condado_origem, b.habilidade_furtividade, b.resistencia_anel "
            + "FROM personagem p "
            + "JOIN raca r ON r.id = p.id_raca "
            + "JOIN localidade l ON l.id = p.id_localidade_origem "
            + "LEFT JOIN elfo e ON e.id_personagem = p.id "
            + "LEFT JOIN humano h ON h.id_personagem = p.id "
            + "LEFT JOIN anao a ON a.id_personagem = p.id "
            + "LEFT JOIN hobbit b ON b.id_personagem = p.id ";

    /**
     * Salva o personagem na tabela "personagem" e na tabela da subclasse
     * dentro de uma transação: ou salva as duas, ou não salva nenhuma.
     */
    public void inserir(Personagem personagem) throws SQLException {
        try (Connection conn = Conexao.getConexao()) {
            conn.setAutoCommit(false);

            try {
                int id = inserirDadosComuns(conn, personagem);
                personagem.setId(id);
                inserirDadosEspecificos(conn, personagem);

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                personagem.setId(0);
                throw e;
            }
        }
    }

    private int inserirDadosComuns(Connection conn, Personagem p) throws SQLException {
        String sql = "INSERT INTO personagem (nome, idade, descricao, titulo, id_raca, id_localidade_origem) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNome());
            ps.setInt(2, p.getIdade());
            ps.setString(3, p.getDescricao());
            ps.setString(4, p.getTitulo());
            ps.setInt(5, p.getRaca().getId());
            ps.setInt(6, p.getLocalidadeOrigem().getId());
            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    return chaves.getInt(1);
                }
            }
        }
        throw new SQLException("Não foi possível obter o id do personagem cadastrado.");
    }

    private void inserirDadosEspecificos(Connection conn, Personagem p) throws SQLException {
        if (p instanceof Elfo elfo) {
            String sql = "INSERT INTO elfo (id_personagem, habilidade_arco, reino_origem, imortal) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, elfo.getId());
                ps.setInt(2, elfo.getHabilidadeArco());
                ps.setString(3, elfo.getReinoOrigem());
                ps.setBoolean(4, elfo.isImortal());
                ps.executeUpdate();
            }
        } else if (p instanceof Humano humano) {
            String sql = "INSERT INTO humano (id_personagem, linhagem, reino, habilidade_combate) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, humano.getId());
                ps.setString(2, humano.getLinhagem());
                ps.setString(3, humano.getReino());
                ps.setInt(4, humano.getHabilidadeCombate());
                ps.executeUpdate();
            }
        } else if (p instanceof Anao anao) {
            String sql = "INSERT INTO anao (id_personagem, tipo_arma, reino_origem, nivel_resistencia) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, anao.getId());
                ps.setString(2, anao.getTipoArma());
                ps.setString(3, anao.getReinoOrigem());
                ps.setInt(4, anao.getNivelResistencia());
                ps.executeUpdate();
            }
        } else if (p instanceof Hobbit hobbit) {
            String sql = "INSERT INTO hobbit (id_personagem, condado_origem, habilidade_furtividade, resistencia_anel) "
                    + "VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, hobbit.getId());
                ps.setString(2, hobbit.getCondadoOrigem());
                ps.setInt(3, hobbit.getHabilidadeFurtividade());
                ps.setInt(4, hobbit.getResistenciaAnel());
                ps.executeUpdate();
            }
        } else {
            throw new SQLException("Tipo de personagem desconhecido: " + p.getClass().getSimpleName());
        }
    }

    public List<Personagem> listarTodos() throws SQLException {
        return consultar(SQL_BASE + "ORDER BY p.nome", null);
    }

    /** Pesquisa personagens cujo nome contenha o texto informado (sem diferenciar maiúsculas). */
    public List<Personagem> pesquisarPorNome(String nome) throws SQLException {
        return consultar(SQL_BASE + "WHERE p.nome LIKE ? ORDER BY p.nome", "%" + nome + "%");
    }

    /** Retorna o personagem com o id informado ou null se não existir. */
    public Personagem buscarPorId(int id) throws SQLException {
        String sql = SQL_BASE + "WHERE p.id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montarPersonagem(rs);
                }
            }
        }
        return null;
    }

    public List<Raca> listarRacas() throws SQLException {
        String sql = "SELECT id, nome, descricao FROM raca ORDER BY nome";
        List<Raca> racas = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                racas.add(new Raca(rs.getInt("id"), rs.getString("nome"), rs.getString("descricao")));
            }
        }
        return racas;
    }

    // Executa a consulta; se "filtro" for null, não há parâmetro a preencher.
    private List<Personagem> consultar(String sql, String filtro) throws SQLException {
        List<Personagem> personagens = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (filtro != null) {
                ps.setString(1, filtro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    personagens.add(montarPersonagem(rs));
                }
            }
        }
        return personagens;
    }

    // Transforma a linha atual do ResultSet no objeto da subclasse correta.
    private Personagem montarPersonagem(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        int idade = rs.getInt("idade");
        String descricao = rs.getString("descricao");
        String titulo = rs.getString("titulo");

        Raca raca = new Raca(rs.getInt("id_raca"), rs.getString("raca_nome"), rs.getString("raca_descricao"));
        Localidade origem = new Localidade(rs.getInt("id_localidade_origem"),
                rs.getString("localidade_nome"), null, null);

        if (rs.getObject("elfo_id") != null) {
            return new Elfo(id, nome, idade, descricao, titulo, raca, origem,
                    rs.getInt("habilidade_arco"), rs.getString("elfo_reino"), rs.getBoolean("imortal"));
        }
        if (rs.getObject("humano_id") != null) {
            return new Humano(id, nome, idade, descricao, titulo, raca, origem,
                    rs.getString("linhagem"), rs.getString("humano_reino"), rs.getInt("habilidade_combate"));
        }
        if (rs.getObject("anao_id") != null) {
            return new Anao(id, nome, idade, descricao, titulo, raca, origem,
                    rs.getString("tipo_arma"), rs.getString("anao_reino"), rs.getInt("nivel_resistencia"));
        }
        if (rs.getObject("hobbit_id") != null) {
            return new Hobbit(id, nome, idade, descricao, titulo, raca, origem,
                    rs.getString("condado_origem"), rs.getInt("habilidade_furtividade"),
                    rs.getInt("resistencia_anel"));
        }
        throw new SQLException("O personagem " + id + " não possui registro em nenhuma tabela de subclasse.");
    }
}
