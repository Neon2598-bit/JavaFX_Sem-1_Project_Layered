package lk.ijse.hnhhigland.dao.custom;

import lk.ijse.hnhhigland.dao.custom.impl.*;

public class DAOFactory {
    private static DAOFactory daoFactory;

    private DAOFactory(){}

    public enum DAOTypes{
        CUSTOMER,
        INVENTORY,
        SUPPLIER,
        SUPPLIER_ITEM,
        CATEGORY,
        PURCHASE,
        PURCHASE_ITEM,
        PAYMENT,
        EXPENSE,
        BILL,
        BILL_ITEM,
        MONTHLY_PROFIT,
        USER,
        QUERY
    }

    public static DAOFactory getInstance(){
        if (daoFactory == null){
            daoFactory = new DAOFactory();
        }
        return daoFactory;
    }

    public SuperDAO getDAO(DAOTypes daoType) {
        return switch (daoType){
            case CUSTOMER -> new CustomerDAOImpl();
            case INVENTORY -> new InventoryDAOImpl();
            case SUPPLIER -> new SupplierDAOImpl();
            case SUPPLIER_ITEM -> new SupplierItemDAOImpl();
            case CATEGORY -> new CategoryDAOImpl();
            case PURCHASE -> new PurchaseDAOImpl();
            case PURCHASE_ITEM -> new PurchaseItemDAOImpl();
            case PAYMENT -> new PaymentDAOImpl();
            case EXPENSE -> new ExpenseDAOImpl();
            case BILL -> new BillDAOImpl();
            case BILL_ITEM -> new BillItemDAOImpl();
            case MONTHLY_PROFIT -> new MonthlyProfitDAOImpl();
            case USER -> new UserDAOImpl();
            case QUERY -> new QueryDAOImpl();
            default -> null;
        };
    }
}
