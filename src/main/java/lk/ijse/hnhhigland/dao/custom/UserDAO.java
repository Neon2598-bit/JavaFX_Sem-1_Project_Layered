package lk.ijse.hnhhigland.dao.custom;

import lk.ijse.hnhhigland.entity.User;

import java.sql.SQLException;

public interface UserDAO extends CrudDAO<User>{
    User authenticateUser(String userName, String password) throws SQLException;
}
