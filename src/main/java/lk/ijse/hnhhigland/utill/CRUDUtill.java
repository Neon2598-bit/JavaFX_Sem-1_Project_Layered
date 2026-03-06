package lk.ijse.hnhhigland.utill;

import lk.ijse.hnhhigland.db.DBConnection;

import java.sql.*;

public class CRUDUtill {

    public static <T> T execute (String sql, Object... params) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        for (int i = 0; i < params.length; i++) {
            preparedStatement.setObject(i + 1, params[i]);
        }

        if (sql.trim().startsWith ("SELECT")) {
            return (T)  preparedStatement.executeQuery();
        } else {
            return (T) (Boolean) (preparedStatement.executeUpdate() > 0);
        }
    }
}