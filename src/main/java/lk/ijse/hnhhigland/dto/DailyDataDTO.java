package lk.ijse.hnhhigland.dto;

import java.time.LocalDate;

public class DailyDataDTO {
    public LocalDate date;
    public double revenue;
    public double cost;
    public double expenses;

    public DailyDataDTO(LocalDate date, double revenue, double cost, double expenses) {
        this.date = date;
        this.revenue = revenue;
        this.cost = cost;
        this.expenses = expenses;
    }
}
