package br.edu.poo.m0001.dao;

import br.edu.poo.m0001.config.Conexao;
import br.edu.poo.m0001.model.Entidade;
import java.sql.*;
import java.util.*;

// Os DAOs concretos fornecem SQL fixo e mapeiam seus próprios campos.
public abstract class BaseDAO<T extends Entidade> implements CrudDAO<T> {
    private final String tabela, inserir, atualizar;
    protected BaseDAO(String tabela, String inserir, String atualizar) {
        this.tabela = tabela; this.inserir = inserir; this.atualizar = atualizar;
    }
    protected abstract T mapear(ResultSet rs) throws SQLException;
    protected abstract void preencher(PreparedStatement ps, T item, boolean edicao) throws SQLException;
    @Override public int cadastrar(T item) throws SQLException {
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(inserir, Statement.RETURN_GENERATED_KEYS)) {
            preencher(ps, item, false); ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
                throw new SQLException("ID não retornado pelo banco.");
            }
        }
    }
    @Override public List<T> listar() throws SQLException { return consultar("SELECT * FROM " + tabela + " ORDER BY id", null); }
    @Override public Optional<T> buscar(int id) throws SQLException {
        return consultar("SELECT * FROM " + tabela + " WHERE id=?", id).stream().findFirst();
    }
    protected List<T> consultar(String sql, Integer parametro) throws SQLException {
        List<T> itens = new ArrayList<>();
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (parametro != null) ps.setInt(1, parametro);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) itens.add(mapear(rs)); }
        }
        return itens;
    }
    @Override public boolean atualizar(T item) throws SQLException {
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(atualizar)) {
            preencher(ps, item, true); return ps.executeUpdate() > 0;
        }
    }
    @Override public boolean excluir(int id) throws SQLException {
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement("DELETE FROM " + tabela + " WHERE id=?")) {
            ps.setInt(1,id); return ps.executeUpdate() > 0;
        }
    }
}
