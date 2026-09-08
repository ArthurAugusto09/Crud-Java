package com.template.validator;

import com.template.model.dto.StreamerDTO;

import java.util.Arrays;
import java.util.List;

public class StreamerValidator implements IStreamerValidator {

    @Override
    public boolean validar(StreamerDTO streamer) {
        List<Validador<String>> validadores = criarValidadores(streamer);

        for (Validador<String> validador : validadores) {
            if (!validador.validar(validador.getValor())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String mensagemErro(StreamerDTO streamer) {
        List<Validador<String>> validadores = criarValidadores(streamer);

        for (Validador<String> validador : validadores) {
            if (!validador.validar(validador.getValor())) {
                return validador.getMensagemErro();
            }
        }
        return "";
    }

    private List<Validador<String>> criarValidadores(StreamerDTO streamer) {
        return Arrays.asList(
                new CampoObrigatorioValidator("Nome", streamer.getNome()),
                new CampoObrigatorioValidator("Conteúdo", streamer.getConteudo()),
                new ConteudoValidator(streamer.getConteudo()),
                new CampoObrigatorioValidator("Plataforma", streamer.getPlataforma())
        );
    }
}