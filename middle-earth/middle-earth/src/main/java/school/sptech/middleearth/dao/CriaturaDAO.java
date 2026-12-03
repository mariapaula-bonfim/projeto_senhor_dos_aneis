package school.sptech.middleearth.dao;

import school.sptech.middleearth.Conexao;
import school.sptech.middleearth.model.Criatura;
import school.sptech.middleearth.model.Localidade;
import school.sptech.middleearth.model.TipoCriatura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CriaturaDAO {

    public void inserir(Criatura criatura) throws SQLException {
        String sql = "INSERT INTO criatura (nome, descricao, nivel_perigo, id_tipo_criatura, id_localidade) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, criatura.getNome());
            ps.setString(2, criatura.getDescricao());
            ps.setInt(3, criatura.getNivelPerigo());
            ps.setInt(4, criatura.getTipoCriatura().getId());
            ps.setInt(5, criatura.getLocalidade().getId());
            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    criatura.setId(chaves.getInt(1));
                }
            }
        }
    }

    public List<Criatura> listarTodos() throws SQLException {
        String sql = "SELECT c.id, c.nome, c.descricao, c.nivel_perigo, "
                + "c.id_tipo_criatura, t.nome AS tipo_nome, "
                + "c.id_localidade, l.nome AS localidade_nome "
                + "FROM criatura c "
                + "JOIN tipo_criatura t ON t.id = c.id_tipo_criatura "
                + "JOIN localidade l ON l.id = c.id_localidade "
                + "ORDER BY c.nome";

        List<Criatura> criaturas = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TipoCriatura tipo = new TipoCriatura(rs.getInt("id_tipo_criatura"), rs.getString("tipo_nome"));
                Localidade localidade = new Localidade(rs.getInt("id_localidade"),
                        rs.getString("localidade_nome"), null, null);

                criaturas.add(new Criatura(rs.getInt("id"), rs.getString("nome"),
                        rs.getString("descricao"), rs.getInt("nivel_perigo"), tipo, localidade));
            }
        }
        return criaturas;
    }

    public List<TipoCriatura> listarTipos() throws SQLException {
        String sql = "SELECT id, nome FROM tipo_criatura ORDER BY nome";
        List<TipoCriatura> tipos = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tipos.add(new TipoCriatura(rs.getInt("id"), rs.getString("nome")));
            }
        }
        return tipos;
    }
}
