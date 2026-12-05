package br.edu.poo.m0001.model;

import java.io.Serializable;

// Classe abstrata: estado e comportamento compartilhados pelas entidades.
public abstract class Entidade implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int id;
    protected Entidade(int id) {
        if (id < 0) throw new IllegalArgumentException("ID inválido.");
        this.id = id;
    }
    public int getId() { return id; }
    public abstract String resumo();
    @Override public String toString() { return resumo(); }
}
