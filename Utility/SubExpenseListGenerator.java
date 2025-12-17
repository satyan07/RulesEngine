package RulesEngine.Utility;

import java.util.HashMap;
import java.util.Map;

import RulesEngine.Model.Expense;
import RulesEngine.Model.ExpenseType;

// This class has both the expense aggregation logic and the expense calculation logic. Hence, it borderline violates SRP .
// SINCE GROUPBY EXPENSETYPE IS A STABLE BUSINESS LOGIC AND NOT AN AXIS OF CHANGE, hence OCP is not violated here.

public class SubExpenseListGenerator {
    @SuppressWarnings("unused")
    public static Map<Integer, Map<ExpenseType, Double>> generateTripMap(Expense[] expenses) {
        Map<Integer, Map<ExpenseType, Double>> tripMap = new HashMap<>();
        for (Expense expense : expenses) {
            int tripIdentifier = expense.getTripId();
            if (tripMap.containsKey(tripIdentifier)) {
                Map<ExpenseType, Double> expenseMap = tripMap.get(tripIdentifier);
                ExpenseType keyVal = expense.getExpenseType();
                if (expenseMap.containsKey((ExpenseType) keyVal)) {
                    double amount = expenseMap.get(keyVal);
                    amount += expense.getAmount();
                    expenseMap.put(keyVal, amount);
                } else {
                    expenseMap.put(expense.getExpenseType(), expense.getAmount());
                }
            } else {
                Map<ExpenseType, Double> expenseMap = new HashMap<>();
                expenseMap.put(expense.getExpenseType(), expense.getAmount());
                tripMap.put(tripIdentifier, expenseMap);
            }
        }
        return tripMap;
    }
}
