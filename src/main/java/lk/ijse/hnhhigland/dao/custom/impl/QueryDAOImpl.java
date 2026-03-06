package lk.ijse.hnhhigland.dao.custom.impl;

import lk.ijse.hnhhigland.dao.custom.QueryDAO;
import lk.ijse.hnhhigland.utill.CRUDUtill;
import lk.ijse.hnhhigland.view.tdm.ProductTM;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class QueryDAOImpl implements QueryDAO {

    @Override
    public ResultSet getDailySalesData(Date selectedDate) throws SQLException {
        String query = "SELECT " +
                "b.bill_id, " +
                "TIME(b.bill_date) as bill_time, " +
                "c.customer_name, " +
                "COUNT(si.item_id) as item_count, " +
                "si.total_amount, " +
                "CASE " +
                "    WHEN p.pending_amount > 0 THEN 'Pending' " +
                "    WHEN p.pending_amount = 0 THEN 'Paid' " +
                "    ELSE 'Not Paid' " +
                "END as payment_status, " +
                "u.user_name as cashier " +
                "FROM Bill b " +
                "JOIN Customer c ON b.bill_customer_id = c.customer_id " +
                "JOIN User u ON b.bill_user_id = u.user_id " +
                "JOIN Sale_Item si ON b.bill_id = si.bill_id " +
                "LEFT JOIN Payment p ON b.bill_id = p.bill_id " +
                "WHERE DATE(b.bill_date) = ? " +
                "GROUP BY b.bill_id, c.customer_name, si.total_amount, p.pending_amount, u.user_name " +
                "ORDER BY b.bill_id";

        return CRUDUtill.execute(query, selectedDate);
    }

    @Override
    public ResultSet getSalesByDateRange(LocalDate startDate, LocalDate endDate) throws SQLException {
        String salesQuery =
                "SELECT " +
                        "    b.bill_date, " +
                        "    COALESCE(SUM(si.sub_total - COALESCE(si.discount_amount, 0)), 0) AS daily_revenue, " +
                        "    COALESCE(SUM(si.qty * si.cost_price), 0) AS daily_cost " +
                        "FROM Bill b " +
                        "LEFT JOIN Sale_Item si ON b.bill_id = si.bill_id " +
                        "WHERE b.bill_date BETWEEN ? AND ? " +
                        "GROUP BY b.bill_date " +
                        "ORDER BY b.bill_date";

        return CRUDUtill.execute(salesQuery, startDate, endDate);
    }

    @Override
    public List<ProductTM> getAll() throws SQLException {
        String sql = "SELECT P.*, C.category_name FROM Product P JOIN Category C ON P.item_category = C.category_id";

        ResultSet resultSet = CRUDUtill.execute(sql);

        List<ProductTM> products = new ArrayList<>();
        while (resultSet.next()) {
            products.add(new ProductTM(
                    resultSet.getString("item_id"),
                    resultSet.getString("item_category"),
                    resultSet.getString("item_name"),
                    resultSet.getInt("qty"),
                    resultSet.getDouble("item_unit_price"),
                    resultSet.getDouble("item_cost_price"),
                    resultSet.getString("category_name"),
                    resultSet.getInt("re_order_level")
            ));
        }
        return products;
    }
}
