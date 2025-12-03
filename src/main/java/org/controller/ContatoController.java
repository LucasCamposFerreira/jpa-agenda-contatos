package org.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.dao.ContatoDAO;
import org.kordamp.ikonli.javafx.FontIcon;
import org.model.Contato;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

import java.awt.*;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.scene.paint.Color;
import javafx.scene.Cursor;

public class ContatoController implements Initializable {
    @FXML
    private TableView<Contato> tableContatos;

    @FXML
    private TableColumn<Contato, String> idColumn;

    @FXML
    private TableColumn<Contato, String> nameColumn;

    @FXML
    private TableColumn<Contato, String> emailColumn;


    @FXML
    private TableColumn<Contato, String> phoneColumn;

    @FXML
    private TableColumn<Contato, Void> colActions;

    @FXML
    private Button btnAddContato;

    @FXML
    private void onAddContato(){
        abrirModalAdicionarContato();
    }

    private ContatoDAO contatoDAO = new ContatoDAO();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));

        addActionButtons();
        carregarContatos();
    }

    private void addActionButtons() {
        colActions.setCellFactory(col -> new TableCell<Contato, Void>() {

            private final FontIcon iconEdit = new FontIcon("mdi2p-pencil");
            private final FontIcon iconDelete = new FontIcon("mdi2d-delete");
            private final HBox box = new HBox(10);

            {
                iconEdit.setIconSize(18);
                iconEdit.setIconColor(Color.DODGERBLUE);
                setCursor(Cursor.HAND);

                iconDelete.setIconSize(18);
                iconDelete.setIconColor(Color.RED);
                setCursor(Cursor.HAND);

                iconEdit.setOnMouseClicked(event -> {
                    Contato contato = getTableView().getItems().get(getIndex());
                    abrirModalEditarContato(contato);
                });

                iconDelete.setOnMouseClicked(event -> {
                    Contato contato = getTableView().getItems().get(getIndex());
                    abrirModalConfirmacaoExclusaoContato(contato);
                });

                box.getChildren().addAll(iconEdit, iconDelete);
                box.setStyle("-fx-alignment: center;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(box);
                }
            }
        });
    }



    private void carregarContatos() {
        List<Contato> contatos = contatoDAO.findAll();
        tableContatos.getItems().setAll(contatos);
    }

    public void refreshTable() {
        tableContatos.getItems().clear();
        carregarContatos();
    }

    public void abrirModalAdicionarContato() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/jpaagendacontatos/add-contact-view.fxml"));
            Parent root = loader.load();

            AddContatoController controller = loader.getController();
            controller.setContatoController(this);

            Stage stage = new Stage();
            stage.setTitle("Adicionar contato");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void abrirModalEditarContato(Contato contato) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/jpaagendacontatos/edit-contact-view.fxml"));
            Parent root = loader.load();

            EditContatoController controller = loader.getController();
            controller.setContatoController(this);
            controller.setContato(contato);
            Stage stage = new Stage();
            stage.setTitle("Editar contato");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void abrirModalConfirmacaoExclusaoContato(Contato contato) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/jpaagendacontatos/confirm-delete-view.fxml"));
            Parent root = loader.load();

            ConfirmDeleteController controller = loader.getController();
            controller.setContatoController(this);
            controller.setContato(contato);
            Stage stage = new Stage();
            stage.setTitle("Excluir contato");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

}
