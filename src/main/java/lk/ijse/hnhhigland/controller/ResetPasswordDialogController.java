package lk.ijse.hnhhigland.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;

public class ResetPasswordDialogController {

    @FXML
    private Label lblUsername;

    @FXML
    private PasswordField txtNewPassword;

    @FXML
    private PasswordField txtConfirmPassword;

    private String newPassword;
    private String confirmPassword;
    private boolean reset = false;

    public void setUsername(String username) {
        lblUsername.setText("Username: " + username);
    }

    @FXML
    private void handleReset() {
        newPassword = txtNewPassword.getText().trim();
        confirmPassword = txtConfirmPassword.getText().trim();

        if (!newPassword.isEmpty() && !confirmPassword.isEmpty()) {
            reset = true;
            closeDialog();
        }
    }

    @FXML
    private void handleCancel() {
        reset = false;
        closeDialog();
    }

    private void closeDialog() {
        Stage stage = (Stage) txtNewPassword.getScene().getWindow();
        stage.close();
    }

    public String getNewPassword() {
        return newPassword;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public boolean isReset() {
        return reset;
    }
}