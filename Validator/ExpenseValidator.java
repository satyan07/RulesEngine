package RulesEngine.Validator;

import java.util.Optional;

import RulesEngine.Model.Expense;
import RulesEngine.Model.Violation;

public interface ExpenseValidator {
    public Optional<Violation> validate(Expense expenses);
}
