package br.edu.poo.m0001.dao;

import br.edu.poo.m0001.model.PontoColeta;
import java.sql.*;

public final class PontoColetaDAO extends BaseDAO<PontoColeta> {
    public PontoColetaDAO() {
        super("ponto_coleta", "INSERT INTO ponto_coleta(nome,cep,endereco,cidade,uf) VALUES (?,?,?,?,?)",
            "UPDATE ponto_coleta SET nome=?,cep=?,endereco=?,cidade=?,uf=? WHERE id=?");
    }
    @Override protected PontoColeta mapear(ResultSet rs) throws SQLException {
        return new PontoColeta(rs.getInt("id"), rs.getString("nome"), rs.getString("cep"), rs.getString("endereco"), rs.getString("cidade"), rs.getString("uf"));
    }
    @Override protected void preencher(PreparedStatement ps, PontoColeta p, boolean edicao) throws SQLException {
        ps.setString(1,p.getNome()); ps.setString(2,p.getCep()); ps.setString(3,p.getEndereco());
        ps.setString(4,p.getCidade()); ps.setString(5,p.getUf());
        if (edicao) ps.setInt(6,p.getId());
    }
}
