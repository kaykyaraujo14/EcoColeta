package br.edu.poo.m0001.model;

import br.edu.poo.m0001.util.Validacao;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public final class Material extends Entidade {
    private static final long serialVersionUID = 1L;
    private final String nome;
    private final TipoMaterial tipo;
    private final BigDecimal pesoKg;
    private final LocalDate dataRecebimento;
    private final int pontoId;
    public Material(int id, String nome, TipoMaterial tipo, BigDecimal pesoKg, LocalDate dataRecebimento, int pontoId) {
        super(id);
        this.nome = Validacao.texto(nome, "Nome", 100);
        this.tipo = Objects.requireNonNull(tipo, "Tipo obrigatório");
        this.pesoKg = Validacao.peso(pesoKg);
        this.dataRecebimento = Validacao.data(dataRecebimento);
        this.pontoId = Validacao.id(pontoId);
    }
    public String getNome() { return nome; }
    public TipoMaterial getTipo() { return tipo; }
    public BigDecimal getPesoKg() { return pesoKg; }
    public LocalDate getDataRecebimento() { return dataRecebimento; }
    public int getPontoId() { return pontoId; }
    @Override public String resumo() {
        return String.format("ID: %d | %s | %s | %s kg | %s | Ponto ID: %d", getId(), nome, tipo, pesoKg.toPlainString(), dataRecebimento, pontoId);
    }
}
