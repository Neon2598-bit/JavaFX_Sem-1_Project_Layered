package lk.ijse.hnhhigland.dao.custom;

import java.sql.SQLException;
import java.util.List;

public interface CrudDAO<T> extends SuperDAO{
    boolean save (T dto) throws SQLException;
    List<T> getAll() throws SQLException;
    T search(String id) throws SQLException;
    boolean update (T dto) throws SQLException;
    boolean delete (String id) throws SQLException;
    List<String> getAllIDs() throws SQLException;
    String generateNextID () throws SQLException;
    boolean isExist(String ID) throws SQLException;
    boolean isInUse(String ID) throws SQLException;
    T search(String ID, String id) throws SQLException;
    boolean delete(String ID, String id) throws SQLException;
}
