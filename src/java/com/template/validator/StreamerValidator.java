package com.template.validator;

import com.template.model.dto.StreamerDTO;

public class StreamerValidator {

    public boolean validar(StreamerDTO streamer) {

        if (streamer.getNome() == null
                || streamer.getNome().trim().isEmpty()) {

            return false;
        }

        if (streamer.getConteudo() == null
                || streamer.getConteudo().trim().isEmpty()) {

            return false;
        }

        if (streamer.getPlataforma() == null
                || streamer.getPlataforma().trim().isEmpty()) {

            return false;
        }

        return true;
    }

    public String mensagemErro(StreamerDTO streamer) {

        if (streamer.getNome() == null
                || streamer.getNome().trim().isEmpty()) {

            return "O nome é obrigatório.";
        }

        if (streamer.getConteudo() == null
                || streamer.getConteudo().trim().isEmpty()) {

            return "O conteúdo é obrigatório.";
        }

        if (streamer.getPlataforma() == null
                || streamer.getPlataforma().trim().isEmpty()) {

            return "A plataforma é obrigatória.";
        }

        return "";
    }
}