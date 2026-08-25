package com.template.controller;

import com.template.model.dto.StreamerDTO;
import com.template.service.StreamerService;
import com.template.util.DialogUtil;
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

    private final StreamerService streamerService = new StreamerService();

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

        spSeguidores.getEditor().textProperty().addListener(
                (obs, oldValue, newValue) -> {
                    if (!newValue.matches("\\d*")) {
                        spSeguidores.getEditor().setText(
                                newValue.replaceAll("[^\\d]", "")
                        );
                    }
                }
        );

        limpar();
    }

    @FXML
    private void salvar() {

        StreamerDTO streamer = streamerService.montarDTO(
                txtNome.getText(),
                txtConteudo.getText(),
                cbPlataforma.getValue(),
                spSeguidores.getEditor().getText()
        );

        if (!streamerService.validar(streamer)) {
            DialogUtil.erro(
                    streamerService.mensagemErro(streamer)
            );
            return;
        }

        try {
            streamerService.cadastrar(streamer);

            DialogUtil.sucesso(
                    "Cadastrado com sucesso!"
            );

            limpar();

        } catch (SQLException e) {
            DialogUtil.erro(
                    "Erro ao cadastrar o streamer."
            );
        }
    }

    @FXML
    private void editar() {

        if (idEditando == -1) {
            DialogUtil.erro(
                    "Selecione um streamer para editar."
            );
            return;
        }

        StreamerDTO streamer = streamerService.montarDTO(
                txtNome.getText(),
                txtConteudo.getText(),
                cbPlataforma.getValue(),
                spSeguidores.getEditor().getText()
        );

        streamer.setId(idEditando);

        if (!streamerService.validar(streamer)) {
            DialogUtil.erro(
                    streamerService.mensagemErro(streamer)
            );
            return;
        }

        try {
            streamerService.editar(streamer);

            DialogUtil.sucesso(
                    "Editado com sucesso!"
            );

            limpar();

        } catch (SQLException e) {
            DialogUtil.erro(
                    "Erro ao editar o streamer."
            );
        }
    }

    @FXML
    private void deletar() {

        if (idEditando == -1) {
            DialogUtil.erro(
                    "Selecione um streamer para excluir."
            );
            return;
        }

        if (!DialogUtil.confirmar(
                "Tem certeza que deseja excluir este streamer?")) {
            return;
        }

        try {
            streamerService.deletar(idEditando);

            DialogUtil.sucesso(
                    "Excluído com sucesso!"
            );

            limpar();

        } catch (SQLException e) {
            DialogUtil.erro(
                    "Erro ao excluir o streamer."
            );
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
        StreamerDTO selecionado = tblStreamer.getSelectionModel().getSelectedItem();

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

    private void configurarTabela() {
        colId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        colNome.setCellValueFactory(
                new PropertyValueFactory<>("nome")
        );

        colConteudo.setCellValueFactory(
                new PropertyValueFactory<>("conteudo")
        );

        colPlataforma.setCellValueFactory(
                new PropertyValueFactory<>("plataforma")
        );

        colSeguidores.setCellValueFactory(
                new PropertyValueFactory<>("seguidores")
        );
    }

    private void carregarTabela() {
        try {
            ArrayList<StreamerDTO> lista = streamerService.listar();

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

    private StreamerDTO obterStreamerDosCampos() {

        return streamerService.montarDTO(
                txtNome.getText(),
                txtConteudo.getText(),
                cbPlataforma.getValue(),
                spSeguidores.getEditor().getText()
        );
    }
}