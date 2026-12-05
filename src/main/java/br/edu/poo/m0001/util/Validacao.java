package br.edu.poo.m0001.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public final class Validacao {
    private Validacao() {}
    public static String texto(String valor, String campo, int limite) {
        if (valor == null || valor.isBlank() || valor.trim().length() > limite)
            throw new IllegalArgumentException(campo + " deve ter de 1 a " + limite + " caracteres.");
        return valor.trim();
    }
    public static String cep(String valor) {
        if (valor == null || !valor.trim().matches("[0-9]{5}-?[0-9]{3}"))
            throw new IllegalArgumentException("CEP deve ter 8 dígitos.");
        return valor.trim().replace("-", "");
    }
    public static String uf(String valor) {
        String uf = texto(valor, "UF", 2).toUpperCase(java.util.Locale.ROOT);
        if (!Set.of("AC","AL","AP","AM","BA","CE","DF","ES","GO","MA","MT","MS","MG","PA","PB","PR","PE","PI","RJ","RN","RS","RO","RR","SC","SP","SE","TO").contains(uf))
            throw new IllegalArgumentException("UF inválida.");
        return uf;
    }
    public static int id(int id) {
        if (id <= 0) throw new IllegalArgumentException("ID deve ser positivo.");
        return id;
    }
    public static BigDecimal peso(BigDecimal peso) {
        if (peso == null || peso.signum() <= 0 || peso.stripTrailingZeros().scale() > 3 || peso.compareTo(new BigDecimal("9999999.999")) > 0)
            throw new IllegalArgumentException("Peso deve ser positivo, até 9999999.999 kg e com até 3 casas decimais.");
        return peso.setScale(3);
    }
    public static LocalDate data(LocalDate data) {
        if (data == null || data.isAfter(LocalDate.now()) || data.getYear() < 1000)
            throw new IllegalArgumentException("Data de recebimento inválida ou futura.");
        return data;
    }
}
