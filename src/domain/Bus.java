package domain;

/**
 * Represents a bus transport service charged by a fixed rate per passenger.
 */
public class Bus extends TransportService {
    private double ratePerPassenger;
    private int passengerCount;

    public Bus(int id, double ratePerPassenger, int passengerCount) {
        super(id);
        setRatePerPassenger(ratePerPassenger);
        setPassengerCount(passengerCount);
    }

    public double getRatePerPassenger() {
        return ratePerPassenger;
    }

    public final void setRatePerPassenger(double ratePerPassenger) {
        validateNonNegative(ratePerPassenger, "Rate per passenger");
        this.ratePerPassenger = ratePerPassenger;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public final void setPassengerCount(int passengerCount) {
        if (passengerCount <= 0) {
            throw new IllegalArgumentException("Passenger count must be greater than zero.");
        }
        this.passengerCount = passengerCount;
    }

    @Override
    public double calculateFare() {
        return ratePerPassenger * passengerCount;
    }

    @Override
    public String getServiceType() {
        return "Bus";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Rate/Passenger: $%.2f | Passengers: %d",
                ratePerPassenger, passengerCount);
    }
}