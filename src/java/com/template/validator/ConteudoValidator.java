package com.template.validator;

public class ConteudoValidator implements Validator<String> {

    private final String valor;

    public ConteudoValidator(String valor) {
        this.valor = valor;
    }

    @Override
    public boolean validar(String valor) {
        return valor != null && valor.trim().matches("^[a-zA-ZÀ-ÿ\\s]+$"
        );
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