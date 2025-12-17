package RulesEngine.Validator;

import java.util.Optional;

import RulesEngine.Model.Expense;
import RulesEngine.Model.ExpenseType;
import RulesEngine.Model.Violation;
import RulesEngine.Utility.StringEnums;

public class ValidExpenseValidator implements ExpenseValidator {

    @Override
    public Optional<Violation> validate(Expense expense) {
        if (expense.getExpenseType() == ExpenseType.AIRFARE || expense.getExpenseType() == ExpenseType.ENTERTAINMENT){
            return Optional.of(Violation.of(StringEnums.NOT_VALID_EXPENSE));
        }else{
            return Optional.empty();
        }
    } 
}
