package lk.ijse.hnhhigland.enums;

public enum ExpenseType {
    SALARY("Salary"),
    UTILITIES("Utilities"),
    RENT("Rent"),
    MAINTENANCE("Maintenance"),
    TRANSPORT("Transport"),
    OFFICE_SUPPLIES("Office Supplies"),
    MARKETING("Marketing"),
    OTHER("Other");

    private final String displayName;

    ExpenseType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString(){
        return displayName;
    }

    public static String[] getExpenseTypes(){
        ExpenseType[] expenseTypes = values();
        String[] expenseTypeNames = new String[expenseTypes.length];
        for (int i = 0; i < expenseTypes.length; i++) {
            expenseTypeNames[i] = expenseTypes[i].getDisplayName();
        }
        return expenseTypeNames;
    }
}
