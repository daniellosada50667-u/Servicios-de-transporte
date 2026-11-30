package domain;

/**
 * Represents a boat transport service charged by base fare, distance traveled, and boarding fee.
 */
public class Boat extends TransportService {
    private double baseFare;
    private double ratePerKm;
    private double distance;
    private double boardingFee;

    public Boat(int id, double baseFare, double ratePerKm, double distance, double boardingFee) {
        super(id);
        setBaseFare(baseFare);
        setRatePerKm(ratePerKm);
        setDistance(distance);
        setBoardingFee(boardingFee);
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

    public double getBoardingFee() {
        return boardingFee;
    }

    public final void setBoardingFee(double boardingFee) {
        validateNonNegative(boardingFee, "Boarding fee");
        this.boardingFee = boardingFee;
    }

    @Override
    public double calculateFare() {
        return baseFare + (ratePerKm * distance) + boardingFee;
    }

    @Override
    public String getServiceType() {
        return "Boat";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Base Fare: $%.2f | Rate/km: $%.2f | Distance: %.2f km | Boarding Fee: $%.2f",
                baseFare, ratePerKm, distance, boardingFee);
    }
}