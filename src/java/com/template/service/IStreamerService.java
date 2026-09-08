package com.template.service;

import com.template.model.dto.StreamerDTO;
import java.sql.SQLException;
import java.util.ArrayList;

public interface IStreamerService {
    StreamerDTO montarDTO(String nome, String conteudo, String plataforma, String seguidores);
    void cadastrar(StreamerDTO streamer) throws SQLException;
    void editar(StreamerDTO streamer) throws SQLException;
    void deletar(int id) throws SQLException;
    ArrayList<StreamerDTO> listar() throws SQLException;
}