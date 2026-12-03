package school.sptech.middleearth.dao;

import school.sptech.middleearth.Conexao;
import school.sptech.middleearth.model.Localidade;
import school.sptech.middleearth.model.TipoLocalidade;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LocalidadeDAO {

    public void inserir(Localidade localidade) throws SQLException {
        String sql = "INSERT INTO localidade (nome, descricao, id_tipo_localidade) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, localidade.getNome());
            ps.setString(2, localidade.getDescricao());
            ps.setInt(3, localidade.getTipoLocalidade().getId());
            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    localidade.setId(chaves.getInt(1));
                }
            }
        }
    }

    public List<Localidade> listarTodos() throws SQLException {
        String sql = "SELECT l.id, l.nome, l.descricao, l.id_tipo_localidade, t.nome AS tipo_nome "
                + "FROM localidade l "
                + "JOIN tipo_localidade t ON t.id = l.id_tipo_localidade "
                + "ORDER BY l.nome";

        List<Localidade> localidades = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TipoLocalidade tipo = new TipoLocalidade(rs.getInt("id_tipo_localidade"), rs.getString("tipo_nome"));
                localidades.add(new Localidade(rs.getInt("id"), rs.getString("nome"),
                        rs.getString("descricao"), tipo));
            }
        }
        return localidades;
    }

    public List<TipoLocalidade> listarTipos() throws SQLException {
        String sql = "SELECT id, nome FROM tipo_localidade ORDER BY nome";
        List<TipoLocalidade> tipos = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tipos.add(new TipoLocalidade(rs.getInt("id"), rs.getString("nome")));
            }
        }
        return tipos;
    }
}
