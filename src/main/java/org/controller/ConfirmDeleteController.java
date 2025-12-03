package org.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import lombok.Setter;
import org.dao.ContatoDAO;
import org.model.Contato;

public class ConfirmDeleteController {

    @Setter
    private Contato contato;

    private ContatoController parentController;

    private ContatoDAO contatoDAO = new ContatoDAO();

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnDelete;

    public void setContatoController(ContatoController controller) {
        this.parentController = controller;
    }

    @FXML
    public void onDelete() {
        contatoDAO.delete(contato);
        parentController.refreshTable();

        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();

    }
    @FXML
    public void onCancel() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }
}
