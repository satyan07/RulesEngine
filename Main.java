package RulesEngine;

import java.util.Map;

import RulesEngine.Model.Expense;
import RulesEngine.Model.ExpenseType;
import RulesEngine.RuleEngine.Evaluator;
import RulesEngine.RuleEngine.ExpenseEvaluator;
import RulesEngine.RuleEngine.TripEvaluator;

public class Main {



    public static void main (String[] args){
        Expense[] expenses = new Expense[4];
        expenses[0] = new Expense(1, 11, 80D, ExpenseType.RESTAURANT);
        expenses[1] = new Expense(2, 11, 200D, ExpenseType.AIRFARE);
        expenses[2] = new Expense(3, 22, 40D, ExpenseType.ENTERTAINMENT);
        expenses[3] = new Expense(4, 22, 1770D, ExpenseType.RESTAURANT);
        
        Evaluator eval = new ExpenseEvaluator();
        Map<Integer, String> resultMap = eval.evaluate(expenses);
        Evaluator tripEval = new TripEvaluator();
        Map<Integer, String> resultMapTrip = tripEval.evaluate(expenses);
        System.out.println(resultMap);
        System.out.println(resultMapTrip);
    }
    
}
