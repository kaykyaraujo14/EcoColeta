package br.edu.poo.m0001;
import br.edu.poo.m0001.model.*;
import br.edu.poo.m0001.service.*;
import br.edu.poo.m0001.util.Validacao;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.nio.file.Files;

// Testes sem MySQL ou rede; execute main com assertions explícitas.
public class TesteLocal {
    static int n;
    static void check(boolean b) { if (!b) throw new AssertionError("Teste falhou"); n++; }
    static void invalido(Runnable r) { try { r.run(); throw new AssertionError("Era esperado erro"); } catch (IllegalArgumentException e) { n++; } }
    public static void main(String[] args) throws Exception {
        check(Validacao.cep("01001-000").equals("01001000"));
        invalido(()->Validacao.cep("123")); invalido(()->Validacao.uf("XX"));
        invalido(()->Validacao.peso(BigDecimal.ZERO)); invalido(()->Validacao.peso(new BigDecimal("1.0001")));
        invalido(()->Validacao.data(LocalDate.now().plusDays(1)));
        invalido(()->new PontoColeta(0,"","01001000","Rua A","Cidade","PE"));
        var p = new PontoColeta(1,"Ponto teste","01001000","Rua A","São Paulo","SP");
        var m = new Material(1,"Garrafas",TipoMaterial.PLASTICO,new BigDecimal("2.5"),LocalDate.now(),1);
        check(m.getPontoId()==p.getId() && m.getPesoKg().toPlainString().equals("2.500"));
        var e = ViaCepService.interpretar("<xmlcep><logradouro>Praça da Sé</logradouro><bairro>Sé</bairro><localidade>São Paulo</localidade><uf>SP</uf></xmlcep>");
        check(e.cidade().equals("São Paulo") && e.uf().equals("SP"));
        try { ViaCepService.interpretar("<xmlcep><erro>true</erro></xmlcep>"); throw new AssertionError("CEP inexistente aceito"); } catch (IllegalArgumentException ex) { n++; }
        var arquivo = BackupService.salvar(List.of(p),List.of(m)); check(Files.size(arquivo)>0); Files.delete(arquivo);
        System.out.println(n + " testes locais aprovados.");
    }
}
