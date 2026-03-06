package lk.ijse.hnhhigland.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.UserBO;
import lk.ijse.hnhhigland.bo.custom.impl.UserBOImpl;
import lk.ijse.hnhhigland.dto.UserDTO;

import java.io.IOException;
import java.sql.SQLException;

public class LoginPageFormController {

    @FXML
    private TextField txtUserName;
    @FXML
    private PasswordField txtUserPassword;
    @FXML
    private Button btnLogin;

    private final UserBO userBO = (UserBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.USER);

    @FXML
    public void initialize() {
        btnLogin.setDefaultButton(true);
    }

    @FXML
    public void btnLogin(ActionEvent actionEvent) throws IOException {
        String userName = txtUserName.getText().trim();
        String password = txtUserPassword.getText().trim();

        if (userName.isEmpty() || password.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please fill all the fields").show();
            return;
        }

        try {
            UserDTO user = userBO.authenticateUser(userName, password);

            if (user != null) {
                SessionManager.setCurrentUser(user);
                ((Node) (actionEvent.getSource())).getScene().getWindow().hide();
                new Alert(Alert.AlertType.INFORMATION, "Login Successful").show();

                Stage stage = new Stage();
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Dashboard-Form.fxml"))));
                stage.setFullScreen(true);
                stage.show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Invalid Credentials").show();
                txtUserName.clear();
                txtUserPassword.clear();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    public void registerAccount(MouseEvent mouseEvent) throws IOException {
        try {
            // Load Admin Authentication Dialog
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AdminAuthDialog.fxml"));
            Stage dialogStage = createDialogStage(loader, "Admin Authentication");
            dialogStage.showAndWait();

            AdminAuthDialogController controller = loader.getController();

            if (controller.isAuthenticated()) {
                String adminUsername = controller.getUsername();
                String adminPassword = controller.getPassword();

                UserDTO user = userBO.authenticateUser(adminUsername, adminPassword);

                if (user != null && "Owner".equalsIgnoreCase(user.getUserRole())) {
                    ((Node) (mouseEvent.getSource())).getScene().getWindow().hide();
                    Stage stage = new Stage();
                    stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Register-Page.fxml"))));
                    stage.setFullScreen(true);
                    stage.show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Access Denied! Only Owner can manage users.").show();
                }
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load dialog: " + e.getMessage()).show();
        }
    }

    private Stage createDialogStage(FXMLLoader loader, String title) throws IOException {
        Stage dialogStage = new Stage();
        dialogStage.initModality(Modality.APPLICATION_MODAL);
        dialogStage.initStyle(StageStyle.UNDECORATED);
        dialogStage.setTitle(title);
        dialogStage.setScene(new Scene(loader.load()));
        return dialogStage;
    }

    public static class SessionManager {
        private static UserDTO currentUser;

        public static void setCurrentUser(UserDTO user) {
            currentUser = user;
        }

        public static UserDTO getCurrentUser() {
            return currentUser;
        }

        public static boolean isOwner() {
            return currentUser != null && "Owner".equalsIgnoreCase(currentUser.getUserRole());
        }

        public static void clearSession() {
            currentUser = null;
        }
    }
}