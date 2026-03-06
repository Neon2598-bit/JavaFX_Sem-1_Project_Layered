package lk.ijse.hnhhigland.bo.custom.impl;

import lk.ijse.hnhhigland.bo.custom.UserBO;
import lk.ijse.hnhhigland.dao.custom.DAOFactory;
import lk.ijse.hnhhigland.dao.custom.UserDAO;
import lk.ijse.hnhhigland.dto.UserDTO;
import lk.ijse.hnhhigland.entity.User;

import java.sql.SQLException;
import java.util.List;

public class UserBOImpl implements UserBO {

    private final UserDAO userDAO = (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.USER);

    @Override
    public String generateNextUserID() throws SQLException {
        return userDAO.generateNextID();
    }

    @Override
    public List<String> getAllUserIDs() throws SQLException {
        return userDAO.getAllIDs();
    }

    @Override
    public UserDTO authenticateUser(String userName, String password) throws SQLException {
        User user = userDAO.authenticateUser(userName, password);
        return new UserDTO(user.getUserID(), user.getUserName(), user.getUserPassword(), user.getUserRole());
    }

    @Override
    public boolean isUserExist(String userRole) throws SQLException {
        return userDAO.isExist(userRole);
    }

    @Override
    public UserDTO searchUser(String userName) throws SQLException {
        User user = userDAO.search(userName);
        return new UserDTO(user.getUserID(), user.getUserName(), user.getUserPassword(), user.getUserRole());
    }

    @Override
    public boolean saveUser(UserDTO user) throws SQLException {
        return userDAO.save(new User (user.getUserID(), user.getUserName(), user.getUserPassword(), user.getUserRole()));
    }
}
