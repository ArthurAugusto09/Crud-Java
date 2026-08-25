package com.template.validator;

public class ConteudoValidator
        implements Validador<String> {

    private final String valor;

    public ConteudoValidator(String valor) {
        this.valor = valor;
    }

    @Override
    public boolean validar(String valor) {
        return valor != null &&
                !valor.matches(".*\\d.*");
    }

    @Override
    public String getMensagemErro() {
        return "O campo Conteúdo não pode possuir números.";
    }

    @Override
    public String getValor() {
        return valor;
    }
}