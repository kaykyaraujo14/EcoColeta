package br.edu.poo.m0001.dao;

import br.edu.poo.m0001.model.*;
import java.sql.*;
import java.util.List;

public final class MaterialDAO extends BaseDAO<Material> {
    public MaterialDAO() {
        super("material", "INSERT INTO material(nome,tipo,peso_kg,data_recebimento,ponto_id) VALUES (?,?,?,?,?)",
            "UPDATE material SET nome=?,tipo=?,peso_kg=?,data_recebimento=?,ponto_id=? WHERE id=?");
    }
    @Override protected Material mapear(ResultSet rs) throws SQLException {
        return new Material(rs.getInt("id"), rs.getString("nome"), TipoMaterial.valueOf(rs.getString("tipo")),
            rs.getBigDecimal("peso_kg"), rs.getDate("data_recebimento").toLocalDate(), rs.getInt("ponto_id"));
    }
    @Override protected void preencher(PreparedStatement ps, Material m, boolean edicao) throws SQLException {
        ps.setString(1,m.getNome()); ps.setString(2,m.getTipo().name()); ps.setBigDecimal(3,m.getPesoKg());
        ps.setDate(4,Date.valueOf(m.getDataRecebimento())); ps.setInt(5,m.getPontoId());
        if (edicao) ps.setInt(6,m.getId());
    }
    public List<Material> listarPorPonto(int id) throws SQLException {
        return consultar("SELECT * FROM material WHERE ponto_id=? ORDER BY id", id);
    }
}
