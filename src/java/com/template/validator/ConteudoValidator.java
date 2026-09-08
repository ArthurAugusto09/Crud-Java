package com.template.validator;

public class ConteudoValidator implements Validador<String> {

    private final String valor;

    public ConteudoValidator(String valor) {
        this.valor = valor;
    }

    @Override
    public boolean validar(String valor) {
        // Aceita apenas letras (com acentos) e espaços
        return valor != null && valor.trim().matches("^[a-zA-A-ÿ\\s]+$");
    }

    @Override
    public String getMensagemErro() {
        return "O campo Conteúdo deve conter apenas letras.";
    }

    @Override
    public String getValor() {
        return valor;
    }
}