package br.edu.poo.m0001.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.sql.*;
import java.util.Properties;

public final class Conexao {
    private Conexao() {}
    public static Connection abrir() throws SQLException {
        Properties p = new Properties();
        Path arquivo = Path.of(".env");
        if (Files.exists(arquivo)) {
            try (var leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) { p.load(leitor); }
            catch (IOException e) { throw new SQLException("Não foi possível ler .env", e); }
        }
        String url = obter(p, "DB_URL"), user = obter(p, "DB_USER"), senha = obter(p, "DB_PASSWORD");
        if (url == null || user == null || senha == null)
            throw new SQLException("Configure .env na raiz do projeto (copie .env.example).");
        return DriverManager.getConnection(url, user, senha);
    }
    private static String obter(Properties p, String chave) {
        String valor = System.getenv(chave);
        return valor == null ? p.getProperty(chave) : valor;
    }
}
