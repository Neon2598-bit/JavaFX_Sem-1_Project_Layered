package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.CustomerDAO;
import lk.ijse.hnhhigland.dto.CustomerDTO;
import lk.ijse.hnhhigland.entity.Customer;
import lk.ijse.hnhhigland.utill.CRUDUtill;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAOImpl implements CustomerDAO {

    @Override
    public boolean save (Customer customer) throws SQLException {
        String sql = "INSERT INTO Customer VALUES (?,?,?,?,?)";
        return CRUDUtill.execute(sql, customer.getCustomerID(), customer.getCustomerName(), customer.getCustomerAddress(), customer.getCustomerPhone(), customer.getCustomerDescription());
    }

    @Override
    public List<Customer> getAll() throws SQLException {
        String sql = "SELECT * FROM Customer";

        ResultSet rS = CRUDUtill.execute(sql);

        List<Customer> customers = new ArrayList<>();
        while (rS.next()) {
            customers.add (new Customer(
                    rS.getString("customer_id"),
                    rS.getString("customer_name"),
                    rS.getString("customer_address"),
                    rS.getString("customer_phone"),
                    rS.getString("customer_description")
            ));
        }
        return customers;
    }

    @Override
    public Customer search(String id) throws SQLException {
        String sql = "SELECT * FROM Customer WHERE customer_id = ?";

        ResultSet rS = CRUDUtill.execute(sql,id);

        if (rS.next()) {
            return new Customer(
                    rS.getString("customer_id"),
                    rS.getString("customer_name"),
                    rS.getString("customer_address"),
                    rS.getString("customer_phone"),
                    rS.getString("customer_description")
            );
        }
        return null;
    }

    @Override
    public boolean update(Customer customer) throws SQLException {
        String sql = "UPDATE Customer set customer_name = ?, customer_address = ?, customer_phone = ?, customer_description = ? where customer_id = ?";

        return CRUDUtill.execute(sql,
                customer.getCustomerName(),
                customer.getCustomerAddress(),
                customer.getCustomerPhone(),
                customer.getCustomerDescription(),
                customer.getCustomerID()
        );
    }

    @Override
    public boolean delete (String id) throws SQLException {
        String sql = "DELETE FROM Customer WHERE customer_id = ?";
        return CRUDUtill.execute(sql,id);
    }

    @Override
    public List<String> getAllIDs() throws SQLException {
        String sql = "SELECT customer_id FROM Customer";
        ResultSet rs = CRUDUtill.execute(sql);

        List<String> cusIds = new ArrayList<>();
        while (rs.next()) {
            cusIds.add(rs.getString("customer_id"));
        }
        return cusIds;
    }

    @Override
    public String generateNextID () throws SQLException {
        String sql = "SELECT customer_id FROM Customer ORDER BY customer_id DESC LIMIT 1";
        ResultSet rs = CRUDUtill.execute(sql);

        if (rs.next()) {
            String lastID = rs.getString("customer_id");

            String prefix = lastID.replaceAll("[0-9]", "");
            int number = Integer.parseInt (lastID.replaceAll("[^0-9]",""));
            number++;

            return prefix + String.format("%03d", number);
        } else {
            return "CUS001";
        }
    }

    @Override
    public boolean isExist(String ID) throws SQLException {
        return false;
    }

    @Override
    public boolean isInUse(String ID) throws SQLException {
        return false;
    }

    @Override
    public Customer search(String ID, String id) throws SQLException {
        return null;
    }

    @Override
    public boolean delete(String ID, String id) throws SQLException {
        return false;
    }
}
