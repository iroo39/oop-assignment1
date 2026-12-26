public class ParkingSpot {
    public static final int MAX_FLOOR = 5;
    public static final double MAX_PRICE = 5000;
    public static final double DEFAULT_PRICE = 200;

    private static int nextId = 1;

    private final int id;
    private final String code;
    private final int floor;
    private double pricePerHour;
    private boolean occupied;

    public ParkingSpot(String code, int floor, double pricePerHour) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Code must not be empty");
        }
        if (floor < 0 || floor > MAX_FLOOR) {
            throw new IllegalArgumentException("Floor must be from 0 to " + MAX_FLOOR);
        }
        this.code = code;
        this.floor = floor;
        setPricePerHour(pricePerHour);
        this.occupied = false;
        // the ID is given only after all values are valid
        this.id = nextId++;
    }

    public ParkingSpot(String code) {
        this(code, 0, DEFAULT_PRICE);
    }

    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public int getFloor() {
        return floor;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setPricePerHour(double pricePerHour) {
        if (Double.isNaN(pricePerHour) || pricePerHour < 0 || pricePerHour > MAX_PRICE) {
            throw new IllegalArgumentException("Price must be from 0 to " + MAX_PRICE);
        }
        this.pricePerHour = pricePerHour;
    }

    // returns false if the spot is already taken
    public boolean occupy() {
        if (occupied) {
            return false;
        }
        occupied = true;
        return true;
    }

    // returns false if the spot is already free
    public boolean release() {
        if (!occupied) {
            return false;
        }
        occupied = false;
        return true;
    }

    public double calculateFee(int hours) {
        if (hours < 0) {
            throw new IllegalArgumentException("Hours must not be negative");
        }
        return pricePerHour * hours;
    }

    public void applyDiscount(double percent) {
        if (Double.isNaN(percent) || percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount must be from 0 to 100");
        }
        pricePerHour = pricePerHour * (100 - percent) / 100;
    }

    @Override
    public String toString() {
        return "ParkingSpot{id=" + id + ", code=" + code + ", floor=" + floor
                + ", pricePerHour=" + pricePerHour + ", occupied=" + occupied + "}";
    }
}
