package RulesEngine.Model;

public class Expense {

    private int expenseId;
    private int tripId;
    private double amount;
    private ExpenseType expenseType;
    
    public Expense(int expenseId, int tripId, double amount, ExpenseType expenseType) {
        this.expenseId = expenseId;
        this.tripId = tripId;
        this.amount = amount;
        this.expenseType = expenseType;
    }
    
    public int getExpenseId() {
        return expenseId;
    }
    public int getTripId() {
        return tripId;
    }
    public double getAmount() {
        return amount; 
    }
    public ExpenseType getExpenseType() {
        return expenseType;
    }
    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }
    public void setTripId(int tripId) {
        this.tripId = tripId;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public void setExpenseType(ExpenseType expenseType) {
        this.expenseType = expenseType;                                                                                             
    }
}
