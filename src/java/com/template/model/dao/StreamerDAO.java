package com.template.model.dao;

import com.template.model.Conexao;
import com.template.model.dto.StreamerDTO;

import java.sql.*;
import java.util.ArrayList;

public class StreamerDAO {

    public void cadastrarStreamer(StreamerDTO s)
            throws SQLException {

        String sql = "INSERT INTO streamer "
                + "(nome, conteudo, plataforma, seguidores) "
                + "VALUES (?,?,?,?)";

        try (Connection c = new Conexao().conectBd();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, s.getNome());
            ps.setString(2, s.getConteudo());
            ps.setString(3, s.getPlataforma());
            ps.setInt(4, s.getSeguidores());

            ps.executeUpdate();
        }
    }

    public ArrayList<StreamerDTO> listarStreamers()
            throws SQLException {

        ArrayList<StreamerDTO> lista = new ArrayList<>();

        String sql = "SELECT * FROM streamer ORDER BY id ASC";

        try (Connection c = new Conexao().conectBd();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                StreamerDTO s = new StreamerDTO();

                s.setId(rs.getInt("id"));
                s.setNome(rs.getString("nome"));
                s.setConteudo(rs.getString("conteudo"));
                s.setPlataforma(rs.getString("plataforma"));
                s.setSeguidores(rs.getInt("seguidores"));

                lista.add(s);
            }
        }

        return lista;
    }

    public void editarStreamer(StreamerDTO s)
            throws SQLException {

        String sql = "UPDATE streamer SET "
                + "nome=?, conteudo=?, plataforma=?, seguidores=? "
                + "WHERE id=?";

        try (Connection c = new Conexao().conectBd();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, s.getNome());
            ps.setString(2, s.getConteudo());
            ps.setString(3, s.getPlataforma());
            ps.setInt(4, s.getSeguidores());
            ps.setInt(5, s.getId());

            ps.executeUpdate();
        }
    }

    public void removerStreamer(int id)
            throws SQLException {

        String sql = "DELETE FROM streamer WHERE id=?";

        try (Connection c = new Conexao().conectBd();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }
}