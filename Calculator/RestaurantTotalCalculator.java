package RulesEngine.Calculator;

import java.util.Map;

import RulesEngine.Model.ExpenseType;
import RulesEngine.Model.Trip;

public class RestaurantTotalCalculator implements CalculatorEngine {

    @Override
    public Double calculate(Trip trip) {
        double value = 0.0d;
        for (Map.Entry<ExpenseType, Double> expEntry : trip.getExpenseMap().entrySet()) {
            if (expEntry.getKey().equals(ExpenseType.RESTAURANT)) {
                value += expEntry.getValue();
            }
        }
        return value;
    }
}
