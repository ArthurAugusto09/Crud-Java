package com.template.controller;

import com.template.Validacao.Validacao;
import com.template.model.dao.StreamerDAO;
import com.template.model.dto.StreamerDTO;
import com.template.util.DialogUtil;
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
import javafx.scene.paint.Color;

import java.util.List;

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

    private int idEditando = -1;

    @FXML
    public void initialize() {
        configurarTabela();
        configurarPlataforma();
        configurarSpinner();
        limpar();
    }

    private void configurarTabela() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colConteudo.setCellValueFactory(new PropertyValueFactory<>("conteudo"));
        colPlataforma.setCellValueFactory(new PropertyValueFactory<>("plataforma"));
        colSeguidores.setCellValueFactory(new PropertyValueFactory<>("seguidores"));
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

        spSeguidores.getEditor().textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    if (!newValue.matches("\\d*")) {
                        String somenteDigitos = newValue.replaceAll("[^\\d]", "");
                        spSeguidores.getEditor().setText(somenteDigitos);
                    }
                }
        );
    }

    @FXML
    private void salvar() {

        if (!Validacao.validarPreenchimento(
                txtNome.getText(),
                txtConteudo.getText(),
                cbPlataforma.getValue())) {

            return;
        }

        int seguidores = obterSeguidores();

        if (!Validacao.validarValor(seguidores)) {
            return;
        }

        StreamerDTO streamer = montarDTO();
        StreamerDAO streamerDAO = new StreamerDAO();

        streamerDAO.cadastrarStreamer(streamer);

        DialogUtil.exibirSucesso(
                "Cadastro realizado",
                "Streamer cadastrado com sucesso!"
        );

        limpar();
    }


    @FXML
    private void editar() {
        if (idEditando == -1) {
            DialogUtil.exibirErro(
                    "Erro",
                    "Selecione um streamer para editar."
            );
            return;
        }

        if (!Validacao.validarPreenchimento(
                txtNome.getText(),
                txtConteudo.getText(),
                cbPlataforma.getValue())) {

            return;
        }

        StreamerDTO streamer = montarDTO();
        streamer.setId(idEditando);

        StreamerDAO streamerDAO = new StreamerDAO();
        streamerDAO.editarStreamer(streamer);

        DialogUtil.exibirSucesso(
                "Edição realizada",
                "Streamer editado com sucesso!"
        );

        limpar();
    }


    @FXML
    private void deletar() {
        if (idEditando == -1) {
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

        StreamerDAO streamerDAO = new StreamerDAO();
        streamerDAO.removerStreamer(idEditando);

        DialogUtil.exibirSucesso(
                "Exclusão realizada",
                "Streamer excluído com sucesso!"
        );

        limpar();
    }


    @FXML
    private void limpar() {
        txtNome.clear();
        txtConteudo.clear();
        cbPlataforma.setValue(null);

        if (spSeguidores.getValueFactory() != null) {
            spSeguidores.getValueFactory().setValue(0);
        }

        idEditando = -1;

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
                tblStreamer.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            return;
        }

        idEditando = selecionado.getId();

        txtNome.setText(selecionado.getNome());
        txtConteudo.setText(selecionado.getConteudo());
        cbPlataforma.setValue(selecionado.getPlataforma());

        spSeguidores.getValueFactory()
                .setValue(selecionado.getSeguidores());

        btnSalvar.setDisable(true);
        btnEditar.setDisable(false);
        btnDeletar.setDisable(false);

        lblMensagem.setText("");
    }

    private StreamerDTO montarDTO() {
        StreamerDTO streamer = new StreamerDTO();

        streamer.setNome(txtNome.getText().trim());
        streamer.setConteudo(txtConteudo.getText().trim());
        streamer.setPlataforma(cbPlataforma.getValue());
        streamer.setSeguidores(obterSeguidores());

        return streamer;
    }

    private int obterSeguidores() {

        String textoSeguidores = spSeguidores.getEditor().getText();

        if (textoSeguidores == null || textoSeguidores.trim().isEmpty()) {
            return 0;
        }

        try {
            long valor = Long.parseLong(textoSeguidores);

            // Não permite valores negativos
            if (valor < 0) {
                return -1;
            }

            // Não permite valores maiores que 999.999.999
            if (valor > 999999999) {
                return -1;
            }

            return (int) valor;

        } catch (NumberFormatException e) {
            return -1;
        }
    }


    private void carregarTabela() {
        StreamerDAO streamerDAO = new StreamerDAO();
        List<StreamerDTO> lista = streamerDAO.listarStreamers();

        tblStreamer.setItems(
                FXCollections.observableArrayList(lista)
        );

        lblContador.setText(
                "Total: " + lista.size() + " streamers"
        );
    }
}
