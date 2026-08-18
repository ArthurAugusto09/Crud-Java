package com.template.controller;

import com.template.util.DialogUtil;
import com.template.service.ServicoStreamer;
import com.template.model.dto.StreamerDTO;
import com.template.validator.StreamerValidator;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.ArrayList;

public class MainController {

    @FXML private TextField txtNome, txtConteudo;
    @FXML private ComboBox<String> cbPlataforma;
    @FXML private Spinner<Integer> spSeguidores;
    @FXML private Button btnSalvar, btnEditar, btnDeletar, btnLimpar;
    @FXML private Label lblMensagem, lblContador;

    @FXML private TableView<StreamerDTO> tblStreamer;
    @FXML private TableColumn<StreamerDTO, Integer> colId;
    @FXML private TableColumn<StreamerDTO, String> colNome;
    @FXML private TableColumn<StreamerDTO, String> colConteudo;
    @FXML private TableColumn<StreamerDTO, String> colPlataforma;
    @FXML private TableColumn<StreamerDTO, Integer> colSeguidores;

    private int idEditando = -1;

    private final ServicoStreamer servicoStreamer = new ServicoStreamer();
    private final StreamerValidator validadorStreamer = new StreamerValidator();

    @FXML
    public void initialize() {
        configurarTabela();

        cbPlataforma.setItems(FXCollections.observableArrayList(
                "Twitch", "Youtube", "Tiktok", "Kick", "Outra"
        ));

        spSeguidores.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        0, 999999999, 0
                )
        );

        spSeguidores.getEditor().textProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                spSeguidores.getEditor().setText(
                        newValue.replaceAll("[^\\d]", "")
                );
            }
        });

        limpar();
    }

    private void configurarTabela() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colConteudo.setCellValueFactory(new PropertyValueFactory<>("conteudo"));
        colPlataforma.setCellValueFactory(new PropertyValueFactory<>("plataforma"));
        colSeguidores.setCellValueFactory(new PropertyValueFactory<>("seguidores"));
    }

    @FXML
    private void salvar() {
        StreamerDTO streamer = montarDTO();

        if (!validar(streamer)) {
            return;
        }

        try {
            servicoStreamer.cadastrar(streamer);
            DialogUtil.sucesso("Cadastrado com sucesso!");
            limpar();
        } catch (SQLException e) {
            DialogUtil.erro("Erro ao cadastrar o streamer.");
        }
    }

    @FXML
    private void editar() {
        if (idEditando == -1) {
            DialogUtil.erro("Selecione um streamer para editar.");
            return;
        }

        StreamerDTO streamer = montarDTO();
        streamer.setId(idEditando);

        if (!validar(streamer)) {
            return;
        }

        try {
            servicoStreamer.editar(streamer);
            DialogUtil.sucesso("Editado com sucesso!");
            limpar();
        } catch (SQLException e) {
            DialogUtil.erro("Erro ao editar o streamer.");
        }
    }

    @FXML
    private void deletar() {
        if (idEditando == -1) {
            DialogUtil.erro("Selecione um streamer para excluir.");
            return;
        }

        boolean confirmou = DialogUtil.confirmar(
                "Tem certeza que deseja excluir este streamer?"
        );

        if (!confirmou) {
            return;
        }

        try {
            servicoStreamer.deletar(idEditando);
            DialogUtil.sucesso("Excluído com sucesso!");
            limpar();
        } catch (SQLException e) {
            DialogUtil.erro("Erro ao excluir o streamer.");
        }
    }

    @FXML
    private void limpar() {
        txtNome.clear();
        txtConteudo.clear();
        cbPlataforma.setValue(null);
        spSeguidores.getValueFactory().setValue(0);

        idEditando = -1;
        tblStreamer.getSelectionModel().clearSelection();

        btnSalvar.setDisable(false);
        btnEditar.setDisable(true);
        btnDeletar.setDisable(true);

        carregarTabela();
    }

    @FXML
    private void carregarCampos() {
        StreamerDTO selecionado =
                tblStreamer.getSelectionModel().getSelectedItem();

        if (selecionado != null) {
            idEditando = selecionado.getId();

            txtNome.setText(selecionado.getNome());
            txtConteudo.setText(selecionado.getConteudo());
            cbPlataforma.setValue(selecionado.getPlataforma());
            spSeguidores.getValueFactory().setValue(
                    selecionado.getSeguidores()
            );

            btnSalvar.setDisable(true);
            btnEditar.setDisable(false);
            btnDeletar.setDisable(false);
        }
    }

    private StreamerDTO montarDTO() {
        StreamerDTO streamer = new StreamerDTO();

        streamer.setNome(txtNome.getText());
        streamer.setConteudo(txtConteudo.getText());
        streamer.setPlataforma(cbPlataforma.getValue());

        try {
            int seguidores = Integer.parseInt(
                    spSeguidores.getEditor().getText()
            );
            streamer.setSeguidores(seguidores);
        } catch (NumberFormatException e) {
            streamer.setSeguidores(0);
        }

        return streamer;
    }

    private boolean validar(StreamerDTO streamer) {
        if (!validadorStreamer.validar(streamer)) {
            DialogUtil.erro(validadorStreamer.mensagemErro(streamer)
            );
            return false;
        }

        return true;
    }

    private void carregarTabela() {
        try {
            ArrayList<StreamerDTO> lista = servicoStreamer.listar();

            tblStreamer.setItems(
                    FXCollections.observableArrayList(lista)
            );

            lblContador.setText(
                    "Total: " + lista.size() + " streamers"
            );

        } catch (SQLException e) {
            DialogUtil.erro(
                    "Erro ao carregar os streamers."
            );
        }
    }
}