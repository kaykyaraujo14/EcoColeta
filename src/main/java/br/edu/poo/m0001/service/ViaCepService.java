package br.edu.poo.m0001.service;

import br.edu.poo.m0001.util.Validacao;
import java.io.*;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

public final class ViaCepService {
    public record Endereco(String logradouro, String bairro, String cidade, String uf) {}
    private final HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8)).build();
    public Endereco consultar(String cep) throws IOException, InterruptedException {
        var req = HttpRequest.newBuilder(URI.create("https://viacep.com.br/ws/" + Validacao.cep(cep) + "/xml/"))
            .timeout(Duration.ofSeconds(12)).GET().build();
        var resp = cliente.send(req, HttpResponse.BodyHandlers.ofString(java.nio.charset.StandardCharsets.UTF_8));
        if (resp.statusCode() != 200) throw new IOException("ViaCEP retornou HTTP " + resp.statusCode());
        return interpretar(resp.body());
    }
    public static Endereco interpretar(String xml) throws IOException {
        try {
            var f = DocumentBuilderFactory.newInstance();
            f.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            f.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
            f.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
            f.setXIncludeAware(false); f.setExpandEntityReferences(false);
            Document d = f.newDocumentBuilder().parse(new InputSource(new StringReader(xml)));
            String cidade = campo(d,"localidade"), uf = campo(d,"uf");
            if ("true".equalsIgnoreCase(campo(d,"erro")) || cidade.isBlank() || uf.isBlank())
                throw new IllegalArgumentException("CEP não encontrado.");
            return new Endereco(campo(d,"logradouro"),campo(d,"bairro"),cidade,uf);
        } catch (IllegalArgumentException e) { throw e; }
        catch (Exception e) { throw new IOException("Resposta XML inválida do ViaCEP.",e); }
    }
    private static String campo(Document d, String nome) {
        var lista = d.getElementsByTagName(nome);
        return lista.getLength() == 0 ? "" : lista.item(0).getTextContent();
    }
}
