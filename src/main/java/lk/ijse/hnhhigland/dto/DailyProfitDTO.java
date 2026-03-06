package lk.ijse.hnhhigland.dto;

import java.text.DecimalFormat;

public class DailyProfitDTO {
    private String date;
    private String dayOfWeek;
    private double revenue;
    private double cost;
    private double expenses;
    private double profit;
    private double margin;

    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("#,##0.00");
    private static final DecimalFormat PERCENT_FORMAT = new DecimalFormat("0.00");

    public DailyProfitDTO(String date, String dayOfWeek, double revenue,
                          double cost, double expenses) {
        this.date = date;
        this.dayOfWeek = dayOfWeek;
        this.revenue = revenue;
        this.cost = cost;
        this.expenses = expenses;
        this.profit = revenue - cost - expenses;
        this.margin = revenue == 0 ? 0 : (profit / revenue) * 100;
    }

    // Getters
    public String getDate() {
        return date;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public double getRevenue() {
        return revenue;
    }

    public double getCost() {
        return cost;
    }

    public double getExpenses() {
        return expenses;
    }

    public double getProfit() {
        return profit;
    }

    public double getMargin() {
        return margin;
    }

    // Formatted getters for TableView
    public String getRevenueFormatted() {
        return "Rs. " + CURRENCY_FORMAT.format(revenue);
    }

    public String getCostFormatted() {
        return "Rs. " + CURRENCY_FORMAT.format(cost);
    }

    public String getExpensesFormatted() {
        return "Rs. " + CURRENCY_FORMAT.format(expenses);
    }

    public String getProfitFormatted() {
        return "Rs. " + CURRENCY_FORMAT.format(profit);
    }

    public String getMarginFormatted() {
        return PERCENT_FORMAT.format(margin) + "%";
    }

    // Setters
    public void setDate(String date) {
        this.date = date;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
        recalculate();
    }

    public void setCost(double cost) {
        this.cost = cost;
        recalculate();
    }

    public void setExpenses(double expenses) {
        this.expenses = expenses;
        recalculate();
    }

    private void recalculate() {
        this.profit = revenue - cost - expenses;
        this.margin = revenue == 0 ? 0 : (profit / revenue) * 100;
    }

    @Override
    public String toString() {
        return "DailyProfitDto{" +
                "date='" + date + '\'' +
                ", dayOfWeek='" + dayOfWeek + '\'' +
                ", revenue=" + revenue +
                ", cost=" + cost +
                ", expenses=" + expenses +
                ", profit=" + profit +
                ", margin=" + margin +
                '}';
    }
}