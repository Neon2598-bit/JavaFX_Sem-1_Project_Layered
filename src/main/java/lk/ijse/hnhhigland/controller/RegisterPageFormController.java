package lk.ijse.hnhhigland.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import lk.ijse.hnhhigland.bo.custom.BOFactory;
import lk.ijse.hnhhigland.bo.custom.UserBO;
import lk.ijse.hnhhigland.bo.custom.impl.UserBOImpl;
import lk.ijse.hnhhigland.dto.UserDTO;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class RegisterPageFormController implements Initializable {
    public TextField txtUserId;
    public TextField txtUserName;
    public PasswordField txtUserPassword;
    public PasswordField txtConfirmPassword;
    public ComboBox cmbUserRole;
    public Button btnRegister;
    public StackPane root;

    private final UserBO userBO = (UserBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.USER);

    public void btnRegister(ActionEvent actionEvent) {
        String id = txtUserId.getText();
        String name = txtUserName.getText();
        String setPass = txtUserPassword.getText();
        String checkPass = txtConfirmPassword.getText();
        String role = cmbUserRole.getValue().toString();

        if (!setPass.equals(checkPass)){
            new Alert (Alert.AlertType.ERROR,"Passwords do not match").show();
            return;
        }

        try {

            UserDTO userExists = userBO.searchUser(name);

            if (userExists != null) {
                new Alert (Alert.AlertType.ERROR,"User Name Already Exist, Try Different Name...").show();
                return;
            }

            boolean ownerExists = userBO.isUserExist(role);

            if (ownerExists){
                new Alert (Alert.AlertType.ERROR,"Owner Already Exist, Only One Owner Can Exist").show();
                return;
            }

            UserDTO user = new UserDTO(id,name,setPass,role);

            boolean checkRegister = userBO.saveUser(user);

            if (checkRegister) {
                new Alert (Alert.AlertType.CONFIRMATION,"User Added Successfully").show();
                generateId();
            }else{
                new Alert (Alert.AlertType.ERROR, "User Couldn't Add");
            }
        } catch (SQLException e) {
            new Alert (Alert.AlertType.ERROR,"Database Error"+e.getMessage()).show();
        }
    }

    public void goToLogin(MouseEvent mouseEvent) throws IOException {
        ((Node)(mouseEvent.getSource())).getScene().getWindow().hide();
        Stage stage = new Stage();
        stage.setScene (new Scene(FXMLLoader.load(getClass().getResource("/view/Login-Page.fxml"))));
        stage.setFullScreen(true);
        stage.show();
    }

    private void loadCMBUserRole () {
        ObservableList < String > role = FXCollections.observableArrayList();
        role.add ("Owner");
        role.add ("Cashier");

        cmbUserRole.setItems(role);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadCMBUserRole();
        try {
            generateId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void generateId () throws SQLException {
        String id = userBO.generateNextUserID();
        txtUserId.setText(id);
    }
}
