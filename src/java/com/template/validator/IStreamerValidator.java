package com.template.validator;

import com.template.model.dto.StreamerDTO;

public interface IStreamerValidator {

    boolean validar(StreamerDTO streamer);

    String mensagemErro(StreamerDTO streamer);
}