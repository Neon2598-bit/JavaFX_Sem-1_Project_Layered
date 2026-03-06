package lk.ijse.hnhhigland.main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lk.ijse.hnhhigland.dao.custom.UserDAO;
import lk.ijse.hnhhigland.dao.custom.impl.UserDAOImpl;

import java.util.List;

public class Starter extends Application {

    private final UserDAO userDAO =  new UserDAOImpl();

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        List<String> userIds = userDAO.getAllIDs();

        if (userIds.isEmpty()) {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Register-Page.fxml"))));
            stage.setFullScreen(true);
            stage.show();
        } else {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Login-Page.fxml"))));
            stage.setFullScreen(true);
            stage.show();
        }
    }
}
