package RulesEngine.RuleEngine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import RulesEngine.Model.Expense;
import RulesEngine.Model.ExpenseType;
import RulesEngine.Model.Violation;
import RulesEngine.Registry.Registry;
import RulesEngine.Utility.StringEnums;
import RulesEngine.Validator.ExpenseValidator;

public class ExpenseEvaluator implements Evaluator {
    private Map<ExpenseType, List<ExpenseValidator>> expenseValidators;
    private List<ExpenseValidator> allExpenseValidators;

    @Override
    public Map<Integer, String> evaluate(Expense[] expenses) {
        expenseValidators = Registry.getExpenseSpecificRules();
        allExpenseValidators = Registry.getAllExpenseRules();
        Map<Integer, String> verifList = evaluate(expenses, expenseValidators, allExpenseValidators);
        return verifList;
    }

    public Map<Integer, String> evaluate(Expense[] expenses,
            Map<ExpenseType, List<ExpenseValidator>> expenseValidators,
            List<ExpenseValidator> allExpenseValidators) {
        Map<Integer, String> finalVerMap = new HashMap<>();
        for (Expense exp : expenses) {
            List<Optional<Violation>> checkList = new ArrayList<>();

            ExpenseType type = exp.getExpenseType();
            List<ExpenseValidator> validators = expenseValidators.get(type);
            checkValidation(exp, validators, checkList);
            checkValidation(exp, allExpenseValidators, checkList);

            for (Optional<Violation> optional : checkList) {
                if (!optional.isEmpty()) {
                    finalVerMap.put(exp.getExpenseId(), optional.get().getMessage());
                    break;
                }
            }
            if (!finalVerMap.containsKey(exp.getExpenseId())) {
                finalVerMap.put(exp.getExpenseId(), StringEnums.APPROVED);
            }
        }
        return finalVerMap;
    }

    private void checkValidation(Expense expense, List<ExpenseValidator> expenseValidators,
            List<Optional<Violation>> checkList) {
        for (ExpenseValidator validator : expenseValidators) {
            checkList.add(validator.validate(expense));
        }
    }
}
