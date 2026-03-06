package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.UserDAO;
//import lk.ijse.hnhhigland.dto.UserDTO;
import lk.ijse.hnhhigland.entity.User;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean save(User user) throws SQLException {
        String sql = "INSERT INTO User VALUES (?,?,?,?)";
        return CRUDUtill.execute(sql, user.getUserID(), user.getUserName(), user.getUserPassword(), user.getUserRole());
    }

    @Override
    public List<User> getAll() throws SQLException {
        return List.of();
    }

    @Override
    public User search (String userName) throws SQLException {
        String sql = "SELECT * FROM User WHERE user_name = ?";

        ResultSet rst = CRUDUtill.execute(sql, userName);
        if (rst.next()) {
            return  new User();
        }
        return null;
    }

    @Override
    public boolean update(User dto) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return false;
    }

    @Override
    public boolean isExist(String userRole) throws SQLException {
        String sql = "SELECT * FROM User WHERE user_role = ?";
        ResultSet resultSet = CRUDUtill.execute(sql, userRole);
        return resultSet.next();
    }

    @Override
    public boolean isInUse(String ID) throws SQLException {
        return false;
    }

    @Override
    public User search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }

    @Override
    public User authenticateUser(String userName, String password) throws SQLException {
        String sql = "SELECT * FROM User WHERE user_name = ? AND user_password = ?";
        ResultSet rs = CRUDUtill.execute(sql, userName, password);

        if (rs.next()) {
            return new User(
                    rs.getString("user_id"),
                    rs.getString("user_name"),
                    rs.getString("user_password"),
                    rs.getString("user_role")
            );
        }
        return null;
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT user_id FROM User";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> userIds = new ArrayList<>();
        while (rs.next()) {
            userIds.add(rs.getString("user_id"));
        }
        return userIds;
    }

    @Override
    public String generateNextID () throws SQLException {
        String sql = "SELECT user_id FROM User ORDER BY user_id DESC LIMIT 1";
        ResultSet rs = CRUDUtill.execute(sql);

        if (rs.next()) {
            String lastID = rs.getString ("user_id");

            String prefix = lastID.replaceAll ("[0-9]","");
            int number = Integer.parseInt (lastID.replaceAll ("[^0-9]",""));
            number++;

            return prefix + String.format("%03d", number);
        } else {
            return "U001";
        }
    }
}