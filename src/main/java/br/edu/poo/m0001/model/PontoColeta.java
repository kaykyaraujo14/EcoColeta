package br.edu.poo.m0001.model;

import br.edu.poo.m0001.util.Validacao;

public final class PontoColeta extends Entidade {
    private static final long serialVersionUID = 1L;
    private final String nome, cep, endereco, cidade, uf;
    public PontoColeta(int id, String nome, String cep, String endereco, String cidade, String uf) {
        super(id);
        this.nome = Validacao.texto(nome, "Nome", 100);
        this.cep = Validacao.cep(cep);
        this.endereco = Validacao.texto(endereco, "Endereço", 150);
        this.cidade = Validacao.texto(cidade, "Cidade", 100);
        this.uf = Validacao.uf(uf);
    }
    public String getNome() { return nome; }
    public String getCep() { return cep; }
    public String getEndereco() { return endereco; }
    public String getCidade() { return cidade; }
    public String getUf() { return uf; }
    @Override public String resumo() {
        return String.format("ID: %d | %s | CEP: %s | %s, %s/%s", getId(), nome, cep, endereco, cidade, uf);
    }
}
