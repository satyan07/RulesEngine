package RulesEngine.Validator;

import java.util.Optional;

import RulesEngine.Calculator.CalculatorEngine;
import RulesEngine.Calculator.TripTotalCalculator;
import RulesEngine.Model.Trip;
import RulesEngine.Model.Violation;
import RulesEngine.Utility.StringEnums;

public class MaxAmountTripValidator implements TripValidator {
    private CalculatorEngine tCalculatorEngine;
    private double maxAmount;

    public MaxAmountTripValidator(double maxAmount) {
        this.maxAmount = maxAmount;
        this.tCalculatorEngine = new TripTotalCalculator();
    }

    @Override
    public Optional<Violation> validateTrip(Trip trip) {
        Double amount = tCalculatorEngine.calculate(trip);
        if (amount > maxAmount) {
            return Optional.of(Violation.of(StringEnums.AMOUNT_EXCEEDED));
        } else {
            return Optional.empty();
        }
    }
}
