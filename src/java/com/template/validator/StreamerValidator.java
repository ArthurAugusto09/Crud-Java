package com.template.validator;

import com.template.model.dto.StreamerDTO;

import java.util.Arrays;
import java.util.List;

public class StreamerValidator implements IStreamerValidator {

    @Override
    public boolean validar(StreamerDTO streamer) {

        List<Validator<String>> Validadores = criarValidadores(streamer);

        for (Validator<String> Validator : Validadores) {

            if (!Validator.validar(Validator.getValor())) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String mensagemErro(StreamerDTO streamer) {

        List<Validator<String>> Validadores = criarValidadores(streamer);

        for (Validator<String> Validator : Validadores) {

            if (!Validator.validar(Validator.getValor())) {
                return Validator.getMensagemErro();
            }
        }

        return "";
    }

    private List<Validator<String>> criarValidadores(
            StreamerDTO streamer) {

        return Arrays.asList(
                new CamposObrigatoriosValidator(
                        "Nome",
                        streamer.getNome()
                ),

                new CamposObrigatoriosValidator(
                        "Conteúdo",
                        streamer.getConteudo()
                ),

                new ConteudoValidator(
                        streamer.getConteudo()
                ),

                new CamposObrigatoriosValidator(
                        "Plataforma",
                        streamer.getPlataforma()
                )
        );
    }
}