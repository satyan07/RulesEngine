package RulesEngine.Validator;

import java.util.Optional;

import RulesEngine.Model.Expense;
import RulesEngine.Model.Violation;
import RulesEngine.Utility.StringEnums;

public class MaxAmountValidator implements ExpenseValidator {
    private double maxAmount;

    public MaxAmountValidator(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    public Optional<Violation> validate(Expense expense) {
        if (expense.getAmount() > maxAmount) {
            return Optional.of(Violation.of(StringEnums.AMOUNT_EXCEEDED));
        }
        return Optional.empty();
    }
}
