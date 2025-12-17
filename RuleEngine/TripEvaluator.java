package RulesEngine.RuleEngine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import RulesEngine.Model.Expense;
import RulesEngine.Model.Trip;
import RulesEngine.Model.Violation;
import RulesEngine.Registry.Registry;
import RulesEngine.Service.TripService;
import RulesEngine.Utility.StringEnums;
import RulesEngine.Validator.TripValidator;

public class TripEvaluator implements Evaluator {
    private List<Trip> trips;
    private List<TripValidator> tripValidators;
    private TripService tripService;

    @Override
    public Map<Integer, String> evaluate(Expense[] expenses) {
        tripValidators = Registry.getAllTripRules();
        tripService = new TripService(expenses);
        trips = tripService.populateTripList();
        Map<Integer, String> verifList = evaluate(trips, tripValidators);
        return verifList;
    }

    public Map<Integer, String> evaluate(List<Trip> trips, List<TripValidator> tripValidators) {
        Map<Integer, String> finalVerMap = new HashMap<>();
        for (Trip trip : trips) {
            List<Optional<Violation>> tripCheckList = new ArrayList<>();
            checkTripValidation(trip, tripValidators, tripCheckList);

            for (Optional<Violation> optional : tripCheckList) {
                if (!optional.isEmpty()) {
                    finalVerMap.put(trip.getTripId(), optional.get().getMessage());
                    break;
                }
            }
            if (!finalVerMap.containsKey(trip.getTripId())) {
                finalVerMap.put(trip.getTripId(), StringEnums.APPROVED);
            }
        }
        return finalVerMap;
    }

    private void checkTripValidation(Trip trip, List<TripValidator> tripValidators,
            List<Optional<Violation>> checkList) {
        for (TripValidator validator : tripValidators) {
            checkList.add(validator.validateTrip(trip));
        }
    }

}
