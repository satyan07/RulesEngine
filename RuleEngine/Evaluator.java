package RulesEngine.RuleEngine;

import java.util.Map;

import RulesEngine.Model.Expense;

public interface Evaluator {
    public Map<Integer, String> evaluate(Expense[] expenses);
    
}
