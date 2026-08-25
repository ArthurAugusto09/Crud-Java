package com.template.validator;

import com.template.model.dto.StreamerDTO;

import java.util.List;

public class StreamerValidator {

    private final List<Validador<String>> validadores;

    public StreamerValidator( List<Validador<String>> validadores) {
        this.validadores = validadores;
    }

    public boolean validar(StreamerDTO streamer) {

        for (Validador<String> validador : validadores) {

            if (!validador.validar(validador.getValor())) {
                return false;
            }
        }

        return true;
    }

    public String mensagemErro(StreamerDTO streamer) {

        for (Validador<String> validador : validadores) {

            if (!validador.validar(validador.getValor())) {
                return validador.getMensagemErro();
            }
        }

        return "";
    }
}