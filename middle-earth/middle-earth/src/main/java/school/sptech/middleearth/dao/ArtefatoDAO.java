package school.sptech.middleearth.dao;

import school.sptech.middleearth.Conexao;
import school.sptech.middleearth.model.Artefato;
import school.sptech.middleearth.model.Personagem;
import school.sptech.middleearth.model.TipoArtefato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ArtefatoDAO {

    private final PersonagemDAO personagemDAO = new PersonagemDAO();

    public void inserir(Artefato artefato) throws SQLException {
        String sql = "INSERT INTO artefato (nome, descricao, poder, id_tipo_artefato, id_personagem) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, artefato.getNome());
            ps.setString(2, artefato.getDescricao());
            ps.setString(3, artefato.getPoder());
            ps.setInt(4, artefato.getTipoArtefato().getId());

            if (artefato.getPersonagem() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, artefato.getPersonagem().getId());
            }
            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    artefato.setId(chaves.getInt(1));
                }
            }
        }
    }

    public List<Artefato> listarTodos() throws SQLException {
        String sql = "SELECT a.id, a.nome, a.descricao, a.poder, "
                + "a.id_tipo_artefato, t.nome AS tipo_nome, a.id_personagem "
                + "FROM artefato a "
                + "JOIN tipo_artefato t ON t.id = a.id_tipo_artefato "
                + "ORDER BY a.nome";

        List<Artefato> artefatos = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TipoArtefato tipo = new TipoArtefato(rs.getInt("id_tipo_artefato"), rs.getString("tipo_nome"));

                // id_personagem pode ser NULL no banco (artefato sem portador)
                int idPersonagem = rs.getInt("id_personagem");
                Personagem personagem = null;
                if (!rs.wasNull()) {
                    personagem = personagemDAO.buscarPorId(idPersonagem);
                }

                artefatos.add(new Artefato(rs.getInt("id"), rs.getString("nome"),
                        rs.getString("descricao"), rs.getString("poder"), tipo, personagem));
            }
        }
        return artefatos;
    }

    public List<TipoArtefato> listarTipos() throws SQLException {
        String sql = "SELECT id, nome FROM tipo_artefato ORDER BY nome";
        List<TipoArtefato> tipos = new ArrayList<>();

        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tipos.add(new TipoArtefato(rs.getInt("id"), rs.getString("nome")));
            }
        }
        return tipos;
    }
}
