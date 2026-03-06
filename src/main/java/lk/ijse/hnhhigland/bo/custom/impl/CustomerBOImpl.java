package lk.ijse.hnhhigland.bo.custom.impl;

import lk.ijse.hnhhigland.bo.custom.CustomerBO;
import lk.ijse.hnhhigland.dao.custom.CustomerDAO;
import lk.ijse.hnhhigland.dao.custom.DAOFactory;
import lk.ijse.hnhhigland.dto.CustomerDTO;
import lk.ijse.hnhhigland.entity.Customer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerBOImpl implements CustomerBO {

    private final CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);

    @Override
    public boolean saveCustomer(CustomerDTO customer) throws SQLException {
        return customerDAO.save(new Customer(customer.getCustomerID(), customer.getCustomerName(), customer.getCustomerAddress(),customer.getCustomerPhone(), customer.getCustomerDescription()));
    }

    @Override
    public List<CustomerDTO> getAllCustomer() throws SQLException {
        List<Customer> customerList = customerDAO.getAll();
        List<CustomerDTO> customerDTOList = new ArrayList<>();
        for (Customer customer : customerList) {
            customerDTOList.add(new CustomerDTO(customer.getCustomerID(), customer.getCustomerName(), customer.getCustomerAddress(), customer.getCustomerPhone(), customer.getCustomerDescription()));
        }
        return customerDTOList;
    }

    @Override
    public CustomerDTO searchCustomer(String id) throws SQLException {
        Customer customer = customerDAO.search(id);
        return new CustomerDTO(customer.getCustomerID(), customer.getCustomerName(), customer.getCustomerAddress(), customer.getCustomerPhone(), customer.getCustomerDescription());
    }

    @Override
    public boolean updateCustomer(CustomerDTO customer) throws SQLException {
        return customerDAO.update(new Customer(customer.getCustomerName(), customer.getCustomerAddress(), customer.getCustomerPhone(), customer.getCustomerDescription()));
    }

    @Override
    public boolean deleteCustomer(String id) throws SQLException {
        return customerDAO.delete(id);
    }

    @Override
    public List<String> getAllCustomerIDs() throws SQLException {
        List<String> stringList = customerDAO.getAllIDs();
        return stringList;
    }

    @Override
    public String generateNextCustomerID() throws SQLException {
        return customerDAO.generateNextID();
    }
}
