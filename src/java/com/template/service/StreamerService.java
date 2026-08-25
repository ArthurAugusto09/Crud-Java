package com.template.service;

import com.template.model.dao.StreamerDAO;
import com.template.model.dto.StreamerDTO;
import com.template.validator.CampoObrigatorioValidator;
import com.template.validator.ConteudoValidator;
import com.template.validator.Validador;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StreamerService {

    private final StreamerDAO streamerDAO = new StreamerDAO();

    public StreamerDTO montarDTO(
            String nome,
            String conteudo,
            String plataforma,
            String seguidores) {

        StreamerDTO streamer = new StreamerDTO();

        streamer.setNome(nome);
        streamer.setConteudo(conteudo);
        streamer.setPlataforma(plataforma);

        try {
            streamer.setSeguidores(
                    Integer.parseInt(seguidores)
            );
        } catch (NumberFormatException e) {
            streamer.setSeguidores(0);
        }

        return streamer;
    }

    public boolean validar(StreamerDTO streamer) {

        List<Validador<String>> validadores =
                criarValidadores(streamer);

        for (Validador<String> validador : validadores) {

            if (!validador.validar(validador.getValor())) {
                return false;
            }
        }

        return true;
    }

    public String mensagemErro(StreamerDTO streamer) {

        List<Validador<String>> validadores =
                criarValidadores(streamer);

        for (Validador<String> validador : validadores) {

            if (!validador.validar(validador.getValor())) {
                return validador.getMensagemErro();
            }
        }

        return "";
    }

    private List<Validador<String>> criarValidadores(
            StreamerDTO streamer) {

        return Arrays.asList(

                new CampoObrigatorioValidator(
                        "Nome",
                        streamer.getNome()
                ),

                new CampoObrigatorioValidator(
                        "Conteúdo",
                        streamer.getConteudo()
                ),

                new ConteudoValidator(
                        streamer.getConteudo()
                ),

                new CampoObrigatorioValidator(
                        "Plataforma",
                        streamer.getPlataforma()
                )
        );
    }

    public void cadastrar(StreamerDTO streamer)
            throws SQLException {

        streamerDAO.cadastrarStreamer(streamer);
    }

    public void editar(StreamerDTO streamer)
            throws SQLException {

        streamerDAO.editarStreamer(streamer);
    }

    public void deletar(int id)
            throws SQLException {

        streamerDAO.removerStreamer(id);
    }

    public ArrayList<StreamerDTO> listar()
            throws SQLException {

        return streamerDAO.listarStreamers();
    }
}