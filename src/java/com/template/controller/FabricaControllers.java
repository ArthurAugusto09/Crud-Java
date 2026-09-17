package com.template.controller;

import com.template.service.IStreamerService;
import com.template.service.StreamerService;
import com.template.validator.IStreamerValidator;
import com.template.validator.StreamerValidator;

public class FabricaControllers {

    public static MainController criarMainController() {

        IStreamerService streamerService =
                new StreamerService();

        IStreamerValidator streamerValidator =
                new StreamerValidator();

        return new MainController(
                streamerService,
                streamerValidator
        );
    }
}