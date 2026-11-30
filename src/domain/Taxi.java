package domain;

/**
 * Represents a taxi transport service charged by base fare plus distance traveled.
 */
public class Taxi extends TransportService {
    private double baseFare;
    private double ratePerKm;
    private double distance;

    public Taxi(int id, double baseFare, double ratePerKm, double distance) {
        super(id);
        setBaseFare(baseFare);
        setRatePerKm(ratePerKm);
        setDistance(distance);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public final void setBaseFare(double baseFare) {
        validateNonNegative(baseFare, "Base fare");
        this.baseFare = baseFare;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public final void setRatePerKm(double ratePerKm) {
        validateNonNegative(ratePerKm, "Rate per kilometer");
        this.ratePerKm = ratePerKm;
    }

    public double getDistance() {
        return distance;
    }

    public final void setDistance(double distance) {
        validateNonNegative(distance, "Distance");
        this.distance = distance;
    }

    @Override
    public double calculateFare() {
        return baseFare + (ratePerKm * distance);
    }

    @Override
    public String getServiceType() {
        return "Taxi";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Base Fare: $%.2f | Rate/km: $%.2f | Distance: %.2f km",
                baseFare, ratePerKm, distance);
    }
}