package RulesEngine.Model;

import java.util.Map;

public class Trip {
    private int tripId;
    private Map <ExpenseType, Double> expenseMap;
    private Double totalAmount;

    public Trip(int tripId, Map<ExpenseType, Double> expenseMap) {
        this.tripId = tripId;
        this.expenseMap = expenseMap;
    }

    public int getTripId() {
        return tripId;
    }

    public void setTripId(int tripId) {
        this.tripId = tripId;
    }

    public Map<ExpenseType, Double> getExpenseMap() {
        return expenseMap;
    }

    public void setExpenseMap(Map<ExpenseType, Double> expenseMap) {
        this.expenseMap = expenseMap;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
