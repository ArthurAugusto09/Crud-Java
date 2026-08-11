package com.template.Validacao;

import com.template.util.DialogUtil;

public class Validacao {

    public static boolean validarPreenchimento(
            String nome,
            String conteudo,
            String plataforma) {

        if (nome == null || nome.trim().isEmpty()
                || conteudo == null || conteudo.trim().isEmpty()
                || plataforma == null) {

            DialogUtil.exibirErro(
                    "Erro de Validação",
                    "Todos os campos com * são obrigatórios!"
            );

            return false;
        }

        return true;
    }

    public static boolean validarValor(Integer seguidores) {

        if (seguidores == null) {
            DialogUtil.exibirErro(
                    "Erro de Validação",
                    "A quantidade de seguidores deve ser informada."
            );

            return false;
        }

        if (seguidores < 0 || seguidores > 999999999) {

            DialogUtil.exibirErro(
                    "Erro de Validação",
                    "A quantidade de seguidores deve estar entre 0 e 999.999.999."
            );

            return false;
        }

        return true;
    }

}
