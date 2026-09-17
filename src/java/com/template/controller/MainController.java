package com.template.controller;

import com.template.model.dto.StreamerDTO;
import com.template.service.IStreamerService;
import com.template.util.DialogUtil;
import com.template.validator.IStreamerValidator;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.ArrayList;

public class MainController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtConteudo;

    @FXML
    private ComboBox<String> cbPlataforma;

    @FXML
    private Spinner<Integer> spSeguidores;

    @FXML
    private Button btnSalvar;

    @FXML
    private Button btnEditar;

    @FXML
    private Button btnDeletar;

    @FXML
    private Button btnLimpar;

    @FXML
    private Label lblMensagem;

    @FXML
    private Label lblContador;

    @FXML
    private TableView<StreamerDTO> tblStreamer;

    @FXML
    private TableColumn<StreamerDTO, Integer> colId;

    @FXML
    private TableColumn<StreamerDTO, String> colNome;

    @FXML
    private TableColumn<StreamerDTO, String> colConteudo;

    @FXML
    private TableColumn<StreamerDTO, String> colPlataforma;

    @FXML
    private TableColumn<StreamerDTO, Integer> colSeguidores;

    private final IStreamerService streamerService;
    private final IStreamerValidator streamerValidator;

    public MainController(
            IStreamerService streamerService,
            IStreamerValidator streamerValidator) {

        this.streamerService = streamerService;
        this.streamerValidator = streamerValidator;
    }

    @FXML
    public void initialize() {
        configurarTabela();
        configurarPlataforma();
        configurarSpinner();
        limpar();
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

    private void configurarPlataforma() {

        cbPlataforma.setItems(
                FXCollections.observableArrayList(
                        "Twitch",
                        "Youtube",
                        "Tiktok",
                        "Kick",
                        "Outra"
                )
        );
    }

    private void configurarSpinner() {

        SpinnerValueFactory.IntegerSpinnerValueFactory valueFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        0,
                        999999999,
                        0
                );

        spSeguidores.setValueFactory(valueFactory);

        spSeguidores.getEditor()
                .textProperty()
                .addListener((observable, oldValue, newValue) -> {

                    if (!newValue.matches("\\d*")) {

                        String somenteDigitos =
                                newValue.replaceAll("[^\\d]", "");

                        spSeguidores.getEditor()
                                .setText(somenteDigitos);
                    }
                });
    }

    @FXML
    private void salvar() {

        StreamerDTO streamer = obterStreamerDosCampos();

        if (!streamerValidator.validar(streamer)) {

            DialogUtil.exibirErro(
                    "Erro de Validação",
                    streamerValidator.mensagemErro(streamer)
            );

            return;
        }

        try {

            streamerService.cadastrar(streamer);

            DialogUtil.exibirSucesso(
                    "Cadastro realizado",
                    "Streamer cadastrado com sucesso!"
            );

            limpar();

        } catch (SQLException e) {

            DialogUtil.exibirErro(
                    "Erro",
                    "Erro ao cadastrar o streamer."
            );
        }
    }

    @FXML
    private void editar() {

        StreamerDTO selecionado =
                tblStreamer.getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {

            DialogUtil.exibirErro(
                    "Erro",
                    "Selecione um streamer para editar."
            );

            return;
        }

        StreamerDTO streamer = obterStreamerDosCampos();

        streamer.setId(selecionado.getId());

        if (!streamerValidator.validar(streamer)) {

            DialogUtil.exibirErro(
                    "Erro de Validação",
                    streamerValidator.mensagemErro(streamer)
            );

            return;
        }

        try {

            streamerService.editar(streamer);

            DialogUtil.exibirSucesso(
                    "Edição realizada",
                    "Streamer editado com sucesso!"
            );

            limpar();

        } catch (SQLException e) {

            DialogUtil.exibirErro(
                    "Erro",
                    "Erro ao editar o streamer."
            );
        }
    }

    @FXML
    private void deletar() {

        StreamerDTO selecionado =
                tblStreamer.getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {

            DialogUtil.exibirErro(
                    "Erro",
                    "Selecione um streamer para excluir."
            );

            return;
        }

        boolean confirmou = DialogUtil.confirmar(
                "Confirmação de Exclusão",
                "Tem certeza que deseja excluir este streamer?"
        );

        if (!confirmou) {
            return;
        }

        try {

            streamerService.deletar(
                    selecionado.getId()
            );

            DialogUtil.exibirSucesso(
                    "Exclusão realizada",
                    "Streamer excluído com sucesso!"
            );

            limpar();

        } catch (SQLException e) {

            DialogUtil.exibirErro(
                    "Erro",
                    "Erro ao excluir o streamer."
            );
        }
    }

    @FXML
    private void limpar() {

        txtNome.clear();
        txtConteudo.clear();
        cbPlataforma.setValue(null);

        if (spSeguidores.getValueFactory() != null) {
            spSeguidores.getValueFactory().setValue(0);
        }

        tblStreamer.getSelectionModel().clearSelection();

        btnSalvar.setDisable(false);
        btnEditar.setDisable(true);
        btnDeletar.setDisable(true);

        lblMensagem.setText("");

        carregarTabela();
    }

    @FXML
    private void carregarCampos() {

        StreamerDTO selecionado =
                tblStreamer.getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {
            return;
        }

        txtNome.setText(
                selecionado.getNome()
        );

        txtConteudo.setText(
                selecionado.getConteudo()
        );

        cbPlataforma.setValue(
                selecionado.getPlataforma()
        );

        spSeguidores.getValueFactory()
                .setValue(selecionado.getSeguidores());

        btnSalvar.setDisable(true);
        btnEditar.setDisable(false);
        btnDeletar.setDisable(false);

        lblMensagem.setText("");
    }

    private StreamerDTO obterStreamerDosCampos() {

        return streamerService.montarDTO(
                txtNome.getText(),
                txtConteudo.getText(),
                cbPlataforma.getValue(),
                spSeguidores.getEditor().getText()
        );
    }

    private void carregarTabela() {

        try {

            ArrayList<StreamerDTO> lista =
                    streamerService.listar();

            tblStreamer.setItems(
                    FXCollections.observableArrayList(lista)
            );

            lblContador.setText(
                    "Total: " + lista.size() + " streamers"
            );

        } catch (SQLException e) {

            DialogUtil.exibirErro(
                    "Erro",
                    "Erro ao carregar os streamers."
            );
        }
    }
}