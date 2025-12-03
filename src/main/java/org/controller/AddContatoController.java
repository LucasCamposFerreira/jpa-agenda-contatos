package org.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.dao.ContatoDAO;
import org.model.Contato;

import java.awt.*;

public class AddContatoController {

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtPhone;

    private ContatoController parentController;

    private ContatoDAO contatoDAO = new ContatoDAO();

    public void setContatoController(ContatoController controller) {
        this.parentController = controller;
    }

    @FXML
    private void onSave() {
        String name = txtName.getText();
        String email = txtEmail.getText();
        String phone = txtPhone.getText();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Dados incompletos");
            alert.setHeaderText("Não é possível salvar");
            alert.setContentText("Preencha todos os campos antes de salvar.");
            alert.showAndWait();
            return;
        }

        Contato contato = new Contato();

        contato.setName(name);
        contato.setEmail(email);
        contato.setPhone(phone);

        contatoDAO.save(contato);

        parentController.refreshTable();

        Stage stage = (Stage) txtName.getScene().getWindow();
        stage.close();

    }

    @FXML
    private void onCancel() {
        Stage stage = (Stage) txtName.getScene().getWindow();
        stage.close();
    }
}
