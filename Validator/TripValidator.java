package RulesEngine.Validator;

import java.util.Optional;

import RulesEngine.Model.Trip;
import RulesEngine.Model.Violation;

public interface TripValidator {
    public Optional<Violation> validateTrip(Trip trip);
}
