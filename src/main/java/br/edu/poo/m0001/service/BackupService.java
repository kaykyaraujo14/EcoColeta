package br.edu.poo.m0001.service;

import br.edu.poo.m0001.model.Entidade;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public final class BackupService {
    private BackupService() {}
    // Exporta objetos serializados. Não importa arquivos externos.
    public static Path salvar(List<? extends Entidade> pontos, List<? extends Entidade> materiais) throws IOException {
        Path pasta = Path.of("backup"); Files.createDirectories(pasta);
        Path arquivo = pasta.resolve("ecocoleta-" + UUID.randomUUID() + ".ser");
        List<Entidade> registros = new ArrayList<>(pontos); registros.addAll(materiais);
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(arquivo, StandardOpenOption.CREATE_NEW))) {
            out.writeObject(registros);
        }
        return arquivo.toAbsolutePath();
    }
}
