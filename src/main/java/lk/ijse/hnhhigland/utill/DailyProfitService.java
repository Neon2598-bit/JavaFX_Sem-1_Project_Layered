package lk.ijse.hnhhigland.utill;

import lk.ijse.hnhhigland.dto.DailyDataDTO;
import lk.ijse.hnhhigland.dto.DailyProfitDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DailyProfitService {
    public List<DailyDataDTO> mapSalesResultSet(ResultSet salesRs) throws SQLException {
        List<DailyDataDTO> salesData = new ArrayList<>();

        while (salesRs.next()) {
            LocalDate date = salesRs.getDate("bill_date").toLocalDate();
            double revenue = salesRs.getDouble("daily_revenue");
            double cost = salesRs.getDouble("daily_cost");
            salesData.add(new DailyDataDTO(date, revenue, cost, 0));
        }

        return salesData;
    }

    public void mergeExpensesIntoSalesData(List<DailyDataDTO> salesData, ResultSet expenseRs) throws SQLException {
        while (expenseRs.next()) {
            LocalDate date = expenseRs.getDate("expense_date").toLocalDate();
            double expense = expenseRs.getDouble("daily_expense");

            boolean found = false;
            for (DailyDataDTO data : salesData) {
                if (data.date.equals(date)) {
                    data.expenses = expense;
                    found = true;
                    break;
                }
            }
            if (!found) {
                salesData.add(new DailyDataDTO(date, 0, 0, expense));
            }
        }
    }

    public List<DailyProfitDTO> buildDailyProfitDTOs(List<DailyDataDTO> salesData, LocalDate startDate, LocalDate endDate) {
        List<DailyProfitDTO> dailyProfits = new ArrayList<>();
        LocalDate currentDate = startDate;

        while (!currentDate.isAfter(endDate)) {
            final LocalDate checkDate = currentDate;

            DailyDataDTO data = salesData.stream()
                    .filter(d -> d.date.equals(checkDate))
                    .findFirst()
                    .orElse(new DailyDataDTO(checkDate, 0, 0, 0));

            String dayOfWeek = currentDate.getDayOfWeek()
                    .getDisplayName(TextStyle.SHORT, Locale.ENGLISH);

            DailyProfitDTO dto = new DailyProfitDTO(
                    currentDate.toString(),
                    dayOfWeek,
                    data.revenue,
                    data.cost,
                    data.expenses
            );

            dailyProfits.add(dto);
            currentDate = currentDate.plusDays(1);
        }

        return dailyProfits;
    }
}
