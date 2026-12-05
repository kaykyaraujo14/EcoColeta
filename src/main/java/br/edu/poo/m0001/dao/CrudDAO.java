package br.edu.poo.m0001.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CrudDAO<T> {
    int cadastrar(T entidade) throws SQLException;
    List<T> listar() throws SQLException;
    Optional<T> buscar(int id) throws SQLException;
    boolean atualizar(T entidade) throws SQLException;
    boolean excluir(int id) throws SQLException;
}
