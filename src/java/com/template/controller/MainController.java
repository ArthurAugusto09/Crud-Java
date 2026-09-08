package com.template.controller;

import com.template.Validacao.Validacao;
import com.template.model.dao.StreamerDAO;
import com.template.model.dto.StreamerDTO;
<<<<<<< Updated upstream
=======
import com.template.service.StreamerService;
import com.template.service.IStreamerService;
>>>>>>> Stashed changes
import com.template.util.DialogUtil;
import com.template.validator.IStreamerValidator;
import com.template.validator.StreamerValidator;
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

<<<<<<< Updated upstream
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
=======
    private final IStreamerService streamerService;
    private final IStreamerValidator streamerValidator;

    public MainController() {
        this(new StreamerService(), new StreamerValidator());
    }

    public MainController(IStreamerService streamerService, IStreamerValidator streamerValidator) {
        this.streamerService = streamerService;
        this.streamerValidator = streamerValidator;
    }
>>>>>>> Stashed changes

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

<<<<<<< Updated upstream
    private void configurarPlataforma() {
        cbPlataforma.setItems(
                FXCollections.observableArrayList(
                        "Twitch",
                        "Youtube",
                        "Tiktok",
                        "Kick",
                        "Outra"
                )
=======
        spSeguidores.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 999999999, 0)
>>>>>>> Stashed changes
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

<<<<<<< Updated upstream
        spSeguidores.getEditor().textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    if (!newValue.matches("\\d*")) {
                        String somenteDigitos = newValue.replaceAll("[^\\d]", "");
                        spSeguidores.getEditor().setText(somenteDigitos);
                    }
                }
        );
=======
        spSeguidores.getEditor().textProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                spSeguidores.getEditor().setText(newValue.replaceAll("[^\\d]", ""));
            }
        });

        limpar();
>>>>>>> Stashed changes
    }

    @FXML
    private void salvar() {
<<<<<<< Updated upstream

        if (!Validacao.validarPreenchimento(
                txtNome.getText(),
                txtConteudo.getText(),
                cbPlataforma.getValue())) {

            return;
        }

        int seguidores = obterSeguidores();

        if (!Validacao.validarValor(seguidores)) {
            return;
=======
        StreamerDTO streamer = obterStreamerDosCampos();

        if (!streamerValidator.validar(streamer)) {
            DialogUtil.erro(streamerValidator.mensagemErro(streamer));
            return;
        }

        try {
            streamerService.cadastrar(streamer);
            DialogUtil.sucesso("Cadastrado com sucesso!");
            limpar();
        } catch (SQLException e) {
            DialogUtil.erro("Erro ao cadastrar o streamer.");
>>>>>>> Stashed changes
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
<<<<<<< Updated upstream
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
=======
        StreamerDTO selecionado = tblStreamer.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            DialogUtil.erro("Selecione um streamer para editar.");
            return;
        }

        StreamerDTO streamer = obterStreamerDosCampos();
        streamer.setId(selecionado.getId());

        if (!streamerValidator.validar(streamer)) {
            DialogUtil.erro(streamerValidator.mensagemErro(streamer));
            return;
        }

        try {
            streamerService.editar(streamer);
            DialogUtil.sucesso("Editado com sucesso!");
            limpar();
        } catch (SQLException e) {
            DialogUtil.erro("Erro ao editar o streamer.");
        }
>>>>>>> Stashed changes
    }


    @FXML
    private void deletar() {
<<<<<<< Updated upstream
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
=======
        StreamerDTO selecionado = tblStreamer.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            DialogUtil.erro("Selecione um streamer para excluir.");
            return;
        }

        if (!DialogUtil.confirmar("Tem certeza que deseja excluir este streamer?")) {
            return;
        }

        try {
            streamerService.deletar(selecionado.getId());
            DialogUtil.sucesso("Excluído com sucesso!");
            limpar();
        } catch (SQLException e) {
            DialogUtil.erro("Erro ao excluir o streamer.");
        }
>>>>>>> Stashed changes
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
<<<<<<< Updated upstream
        StreamerDTO selecionado =
                tblStreamer.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            return;
=======
        StreamerDTO selecionado = tblStreamer.getSelectionModel().getSelectedItem();

        if (selecionado != null) {
            txtNome.setText(selecionado.getNome());
            txtConteudo.setText(selecionado.getConteudo());
            cbPlataforma.setValue(selecionado.getPlataforma());
            spSeguidores.getValueFactory().setValue(selecionado.getSeguidores());

            btnSalvar.setDisable(true);
            btnEditar.setDisable(false);
            btnDeletar.setDisable(false);
>>>>>>> Stashed changes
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

<<<<<<< Updated upstream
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
=======
    private void configurarTabela() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colConteudo.setCellValueFactory(new PropertyValueFactory<>("conteudo"));
        colPlataforma.setCellValueFactory(new PropertyValueFactory<>("plataforma"));
        colSeguidores.setCellValueFactory(new PropertyValueFactory<>("seguidores"));
    }

    private void carregarTabela() {
        try {
            ArrayList<StreamerDTO> lista = streamerService.listar();
            tblStreamer.setItems(FXCollections.observableArrayList(lista));
            lblContador.setText("Total: " + lista.size() + " streamers");
        } catch (SQLException e) {
            DialogUtil.erro("Erro ao carregar os streamers.");
        }
    }

    private StreamerDTO obterStreamerDosCampos() {
        return streamerService.montarDTO(
                txtNome.getText(),
                txtConteudo.getText(),
                cbPlataforma.getValue(),
                spSeguidores.getEditor().getText()
>>>>>>> Stashed changes
        );
    }
}
