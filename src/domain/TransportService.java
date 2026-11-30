package domain;

/**
 * Abstract base class representing a passenger transport service.
 */
public abstract class TransportService {
    private int id;

    public TransportService(int id) {
        setId(id);
    }

    public int getId() {
        return id;
    }

    public final void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Service ID must be greater than zero.");
        }
        this.id = id;
    }

    protected static void validateNonNegative(double value, String fieldName) {
        if (value < 0 || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException(fieldName + " cannot be negative.");
        }
    }

    public abstract double calculateFare();

    public abstract String getServiceType();

    @Override
    public String toString() {
        return String.format("ID: %d | Type: %s | Fare: $%.2f",
                id, getServiceType(), calculateFare());
    }
}