package com.template.service;

import com.template.model.dao.StreamerDAO;
import com.template.model.dto.StreamerDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public class StreamerService implements IStreamerService {

    private final StreamerDAO streamerDAO = new StreamerDAO();

    @Override
    public StreamerDTO montarDTO(
            String nome,
            String conteudo,
            String plataforma,
            String seguidores) {

        StreamerDTO streamer = new StreamerDTO();

        streamer.setNome(nome);
        streamer.setConteudo(conteudo);
        streamer.setPlataforma(plataforma);
        streamer.setSeguidores(
                Integer.parseInt(seguidores)
        );

        return streamer;
    }

    @Override
    public void cadastrar(StreamerDTO streamer) throws SQLException {
        streamerDAO.cadastrarStreamer(streamer);
    }

    @Override
    public void editar(StreamerDTO streamer) throws SQLException {
        streamerDAO.editarStreamer(streamer);
    }

    @Override
    public void deletar(int id) throws SQLException {
        streamerDAO.removerStreamer(id);
    }

    @Override
    public ArrayList<StreamerDTO> listar() throws SQLException {
        return streamerDAO.listarStreamers();
    }
}