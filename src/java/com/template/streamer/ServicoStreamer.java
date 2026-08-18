package com.template.streamer;

import com.template.model.dao.StreamerDAO;
import com.template.model.dto.StreamerDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public class ServicoStreamer {

    private StreamerDAO streamerDAO;

    public ServicoStreamer() {
        streamerDAO = new StreamerDAO();
    }

    public void cadastrar(StreamerDTO streamer)
            throws SQLException {

        streamerDAO.cadastrarStreamer(streamer);
    }

    public ArrayList<StreamerDTO> listar()
            throws SQLException {

        return streamerDAO.listarStreamers();
    }

    public void editar(StreamerDTO streamer)
            throws SQLException {

        streamerDAO.editarStreamer(streamer);
    }

    public void deletar(int id)
            throws SQLException {

        streamerDAO.removerStreamer(id);
    }
}