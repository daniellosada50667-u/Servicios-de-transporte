package domain;

/**
 * Represents a train transport service charged by distance traveled plus a fixed railway fee.
 */
public class Train extends TransportService {
    private double ratePerKm;
    private double distance;
    private double railwayFee;

    public Train(int id, double ratePerKm, double distance, double railwayFee) {
        super(id);
        setRatePerKm(ratePerKm);
        setDistance(distance);
        setRailwayFee(railwayFee);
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

    public double getRailwayFee() {
        return railwayFee;
    }

    public final void setRailwayFee(double railwayFee) {
        validateNonNegative(railwayFee, "Railway fee");
        this.railwayFee = railwayFee;
    }

    @Override
    public double calculateFare() {
        return (ratePerKm * distance) + railwayFee;
    }

    @Override
    public String getServiceType() {
        return "Train";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Rate/km: $%.2f | Distance: %.2f km | Railway Fee: $%.2f",
                ratePerKm, distance, railwayFee);
    }
}