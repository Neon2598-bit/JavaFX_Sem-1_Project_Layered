package lk.ijse.hnhhigland.controller;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AdminAuthDialogController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    private String username;
    private String password;
    private boolean authenticated = false;

    @FXML
    private void handleAuthenticate() {
        username = txtUsername.getText().trim();
        password = txtPassword.getText().trim();

        if (!username.isEmpty() && !password.isEmpty()) {
            authenticated = true;
            closeDialog();
        }
    }

    @FXML
    private void handleCancel() {
        authenticated = false;
        closeDialog();
    }

    private void closeDialog() {
        Stage stage = (Stage) txtUsername.getScene().getWindow();
        stage.close();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }
}