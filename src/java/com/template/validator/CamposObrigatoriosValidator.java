package com.template.validator;

public class CamposObrigatoriosValidator implements Validator<String> {

    private final String nomeCampo;
    private final String valor;

    public CamposObrigatoriosValidator(
            String nomeCampo,
            String valor) {

        this.nomeCampo = nomeCampo;
        this.valor = valor;
    }

    @Override
    public boolean validar(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }

    @Override
    public String getMensagemErro() {
        return "O campo '" + nomeCampo + "' é de preenchimento obrigatório.";
    }

    @Override
    public String getValor() {
        return valor;
    }
}