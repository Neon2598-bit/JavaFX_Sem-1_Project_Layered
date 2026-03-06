package lk.ijse.hnhhigland.bo.custom;

import lk.ijse.hnhhigland.dto.UserDTO;

import java.sql.SQLException;
import java.util.List;

public interface UserBO extends SuperBO{
    String generateNextUserID () throws SQLException;
    List<String> getAllUserIDs() throws SQLException;
    UserDTO authenticateUser(String userName, String password) throws SQLException;
    boolean isUserExist(String userRole) throws SQLException;
    UserDTO searchUser (String userName) throws SQLException;
    boolean saveUser(UserDTO user) throws SQLException;
}
