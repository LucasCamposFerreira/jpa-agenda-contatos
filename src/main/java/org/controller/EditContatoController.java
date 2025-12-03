package org.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lombok.Data;
import org.dao.ContatoDAO;
import org.model.Contato;

@Data
public class EditContatoController {

    private Contato contato;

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

    public void setContato(Contato contato) {
        this.contato = contato;
        fillFields();
    }

    public void fillFields() {
        txtName.setText(contato.getName());
        txtEmail.setText(contato.getEmail());
        txtPhone.setText(contato.getPhone());
    }

    @FXML
    public void onSave() {
        contato.setName(txtName.getText());
        contato.setEmail(txtEmail.getText());
        contato.setPhone(txtPhone.getText());

        if (txtName.getText().isEmpty() || txtPhone.getText().isEmpty() || txtEmail.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Dados incompletos");
            alert.setHeaderText("Não é possível salvar");
            alert.setContentText("Preencha todos os campos antes de salvar.");
            alert.showAndWait();
            return;
        }

        contatoDAO.update(contato);

        parentController.refreshTable();

        txtName.getScene().getWindow().hide();
    }

    @FXML
    private void onCancel() {
        Stage stage = (Stage) txtName.getScene().getWindow();
        stage.close();
    }

}
