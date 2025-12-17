package RulesEngine.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import RulesEngine.Model.Expense;
import RulesEngine.Model.ExpenseType;
import RulesEngine.Model.Trip;
import RulesEngine.Utility.SubExpenseListGenerator;

public class TripService{

    private Expense[] expenses;

    public TripService(Expense[] expenses) {
        this.expenses = expenses;
    }

    @SuppressWarnings("unused")
    public List<Trip> populateTripList() {
        List<Trip> tripList = new ArrayList<>();
        for (Map.Entry<Integer, Map<ExpenseType, Double>> entry : SubExpenseListGenerator.generateTripMap(expenses)
                .entrySet()) {
            Trip trip = new Trip(entry.getKey(), entry.getValue());
            tripList.add(trip);
        }
        return tripList;
    }
}
