package domain;

/**
 * Represents an airplane transport service charged by base fare plus luggage weight.
 */
public class Airplane extends TransportService {
    private double baseFare;
    private double ratePerKg;
    private double luggageWeight;

    public Airplane(int id, double baseFare, double ratePerKg, double luggageWeight) {
        super(id);
        setBaseFare(baseFare);
        setRatePerKg(ratePerKg);
        setLuggageWeight(luggageWeight);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public final void setBaseFare(double baseFare) {
        validateNonNegative(baseFare, "Base fare");
        this.baseFare = baseFare;
    }

    public double getRatePerKg() {
        return ratePerKg;
    }

    public final void setRatePerKg(double ratePerKg) {
        validateNonNegative(ratePerKg, "Rate per kilogram");
        this.ratePerKg = ratePerKg;
    }

    public double getLuggageWeight() {
        return luggageWeight;
    }

    public final void setLuggageWeight(double luggageWeight) {
        validateNonNegative(luggageWeight, "Luggage weight");
        this.luggageWeight = luggageWeight;
    }

    @Override
    public double calculateFare() {
        return baseFare + (ratePerKg * luggageWeight);
    }

    @Override
    public String getServiceType() {
        return "Airplane";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Base Fare: $%.2f | Rate/kg: $%.2f | Luggage Weight: %.2f kg",
                baseFare, ratePerKg, luggageWeight);
    }
}