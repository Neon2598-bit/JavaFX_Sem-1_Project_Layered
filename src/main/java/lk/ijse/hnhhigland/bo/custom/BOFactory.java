package lk.ijse.hnhhigland.bo.custom;

import lk.ijse.hnhhigland.bo.custom.impl.*;

public class BOFactory {

    private static BOFactory boFactory;

    private BOFactory() {
    }

    public enum BOTypes{
        CUSTOMER, DASHBOARD, EXPENSE, INVENTORY, PAYMENT, PLACE_ORDER, PURCHASE, REPORT, SUPPLIER, USER
    }

    public static BOFactory getInstance() {
        if (boFactory == null) {
            boFactory = new BOFactory();
        }
        return boFactory;
    }

    public SuperBO getBO (BOTypes boTypes) {
        return switch (boTypes) {
            case CUSTOMER -> new CustomerBOImpl();
            case DASHBOARD -> new DashboardBOImpl();
            case EXPENSE -> new ExpenseBOImpl();
            case INVENTORY -> new InventoryBOImpl();
            case PAYMENT -> new PaymentBOImpl();
            case PLACE_ORDER -> new PlaceOrderBOImpl();
            case PURCHASE -> new PurchasesBOImpl();
            case REPORT -> new ReportBOImpl();
            case SUPPLIER -> new SupplierBOImpl();
            case USER -> new UserBOImpl();
            default -> null;
        };
    }
}
