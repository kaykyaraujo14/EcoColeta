package br.edu.poo.m0001;

import br.edu.poo.m0001.config.Conexao;
import br.edu.poo.m0001.dao.*;
import br.edu.poo.m0001.model.*;
import br.edu.poo.m0001.service.*;
import br.edu.poo.m0001.util.Validacao;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public final class Main {
    private final Scanner entrada = new Scanner(System.in);
    private final PontoColetaDAO pontos = new PontoColetaDAO();
    private final MaterialDAO materiais = new MaterialDAO();
    private final ViaCepService cepService = new ViaCepService();
    public static void main(String[] args) { new Main().executar(); }
    private void executar() {
        try (Connection c = Conexao.abrir()) { System.out.println("MySQL conectado!"); }
        catch (SQLException e) { System.out.println("Falha na conexão: " + e.getMessage()); return; }
        while (true) {
            System.out.println("""
                
                ===== ECOCOLETA =====
                1 - Cadastrar ponto de coleta
                2 - Listar pontos de coleta
                3 - Atualizar ponto de coleta
                4 - Excluir ponto de coleta
                5 - Registrar material reciclável
                6 - Listar materiais
                7 - Atualizar material
                8 - Excluir material
                9 - Consultar CEP (ViaCEP)
                10 - Listar materiais por ponto
                11 - Buscar ponto por ID
                12 - Buscar material por ID
                13 - Relatório de peso por tipo
                14 - Exportar backup serializado
                0 - Sair
                """);
            try {
                String opcao = ler("Opção: ");
                switch (opcao) {
                    case "0" -> { System.out.println("Até logo!"); return; }
                    case "1" -> System.out.println("Ponto cadastrado. ID: " + pontos.cadastrar(dadosPonto(0)));
                    case "2" -> listar(pontos.listar());
                    case "3" -> { int id = id("ID do ponto: "); exigir(pontos.buscar(id)); resultado(pontos.atualizar(dadosPonto(id))); }
                    case "4" -> { int id = id("ID do ponto: "); if (confirmar()) resultado(pontos.excluir(id)); }
                    case "5" -> System.out.println("Material registrado. ID: " + materiais.cadastrar(dadosMaterial(0)));
                    case "6" -> listar(materiais.listar());
                    case "7" -> { int id = id("ID do material: "); exigir(materiais.buscar(id)); resultado(materiais.atualizar(dadosMaterial(id))); }
                    case "8" -> { int id = id("ID do material: "); if (confirmar()) resultado(materiais.excluir(id)); }
                    case "9" -> System.out.println(cepService.consultar(ler("CEP: ")));
                    case "10" -> { int id = id("ID do ponto: "); exigir(pontos.buscar(id)); listar(materiais.listarPorPonto(id)); }
                    case "11" -> System.out.println(exigir(pontos.buscar(id("ID do ponto: "))));
                    case "12" -> System.out.println(exigir(materiais.buscar(id("ID do material: "))));
                    case "13" -> relatorio();
                    case "14" -> System.out.println("Backup salvo em: " + BackupService.salvar(pontos.listar(), materiais.listar()));
                    default -> System.out.println("Opção inválida.");
                }
            } catch (NoSuchElementException e) { System.out.println("Entrada encerrada."); return; }
            catch (DateTimeParseException e) { System.out.println("Data inválida. Use AAAA-MM-DD."); }
            catch (IllegalArgumentException e) { System.out.println("Dados inválidos: " + e.getMessage()); }
            catch (SQLIntegrityConstraintViolationException e) { System.out.println("Operação impedida: existe vínculo com outro registro ou dado inválido."); }
            catch (SQLException e) { System.out.println("Erro de banco: " + e.getMessage()); }
            catch (IOException e) { System.out.println("Erro de rede ou arquivo: " + e.getMessage()); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
        }
    }
    private PontoColeta dadosPonto(int id) throws InterruptedException {
        String nome = Validacao.texto(ler("Nome do ponto: "),"Nome",100);
        String cep = Validacao.cep(ler("CEP: "));
        String rua="", cidade="", uf="";
        try {
            var e = cepService.consultar(cep); rua=e.logradouro(); cidade=e.cidade(); uf=e.uf();
            System.out.println("ViaCEP: " + rua + ", " + cidade + "/" + uf);
        } catch (IOException | IllegalArgumentException e) { System.out.println("Não foi possível consultar o CEP: " + e.getMessage() + ". Preencha o endereço manualmente."); }
        return new PontoColeta(id,nome,cep,comPadrao("Logradouro e número",rua),comPadrao("Cidade",cidade),comPadrao("UF",uf));
    }
    private Material dadosMaterial(int id) throws SQLException {
        String nome = ler("Nome do material: ");
        System.out.println("Tipos: " + Arrays.toString(TipoMaterial.values()));
        TipoMaterial tipo = TipoMaterial.valueOf(ler("Tipo: ").toUpperCase(Locale.ROOT));
        BigDecimal peso = new BigDecimal(ler("Peso em kg: ").replace(',','.'));
        String textoData = ler("Data de recebimento (AAAA-MM-DD; Enter = hoje): ");
        LocalDate data = textoData.isEmpty()?LocalDate.now():LocalDate.parse(textoData);
        listar(pontos.listar()); int ponto = id("ID do ponto de coleta: "); exigir(pontos.buscar(ponto));
        return new Material(id,nome,tipo,peso,data,ponto);
    }
    private void relatorio() throws SQLException {
        Map<TipoMaterial,BigDecimal> totais = new EnumMap<>(TipoMaterial.class);
        for (Material m : materiais.listar()) totais.merge(m.getTipo(),m.getPesoKg(),BigDecimal::add);
        if (totais.isEmpty()) System.out.println("Nenhum material registrado.");
        totais.forEach((tipo,peso)->System.out.println(tipo + ": " + peso.toPlainString() + " kg"));
        System.out.println("Total: " + totais.values().stream().reduce(BigDecimal.ZERO,BigDecimal::add).toPlainString() + " kg");
    }
    private String ler(String msg) { System.out.print(msg); return entrada.nextLine().trim(); }
    private int id(String msg) { return Validacao.id(Integer.parseInt(ler(msg))); }
    private String comPadrao(String msg,String padrao) { String v=ler(msg+" ["+padrao+"]: "); return v.isEmpty()?padrao:v; }
    private boolean confirmar() { return ler("Confirma exclusão? (s/n): ").equalsIgnoreCase("s"); }
    private void resultado(boolean ok) { System.out.println(ok?"Operação realizada.":"Registro não encontrado."); }
    private static <T extends Entidade> T exigir(Optional<T> item) { return item.orElseThrow(()->new IllegalArgumentException("Registro não encontrado.")); }
    private static void listar(List<? extends Entidade> itens) {
        if (itens.isEmpty()) System.out.println("Nenhum registro encontrado.");
        else for (Entidade e:itens) System.out.println(e.resumo());
    }
}
