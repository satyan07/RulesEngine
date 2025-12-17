package RulesEngine.Registry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import RulesEngine.Model.ExpenseType;
import RulesEngine.Validator.ExpenseValidator;
import RulesEngine.Validator.MaxAmountTripValidator;
import RulesEngine.Validator.MaxAmountValidator;
import RulesEngine.Validator.RestaurantAmountTripValidator;
import RulesEngine.Validator.TripValidator;
import RulesEngine.Validator.ValidExpenseValidator;

public class Registry {
    // This class is used to define the business-critical configurations which has
    // been set up by the client
    public static Map<ExpenseType, List<ExpenseValidator>> getExpenseSpecificRules() {
        Map<ExpenseType, List<ExpenseValidator>> expenseRuleMap = new HashMap<>();
        expenseRuleMap.put(ExpenseType.RESTAURANT, List.of(new MaxAmountValidator(75)));
        expenseRuleMap.put(ExpenseType.ENTERTAINMENT, List.of(new ValidExpenseValidator()));
        expenseRuleMap.put(ExpenseType.AIRFARE, List.of(new ValidExpenseValidator()));
        return expenseRuleMap;
    }

    public static List<ExpenseValidator> getAllExpenseRules() {
        return List.of(new MaxAmountValidator(250));
    }

    public static List<TripValidator> getAllTripRules() {
        return List.of(new MaxAmountTripValidator(2000), new RestaurantAmountTripValidator(1000));
    }
}
