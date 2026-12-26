public class ParkingLot {
    private final ParkingSpot[] spots;
    private int count;

    public ParkingLot(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        spots = new ParkingSpot[capacity];
        count = 0;
    }

    public int getCount() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == spots.length;
    }

    // returns false if the lot is full or the spot is already in it
    public boolean add(ParkingSpot spot) {
        if (spot == null) {
            throw new IllegalArgumentException("Spot must not be null");
        }
        if (isFull() || findById(spot.getId()) != null) {
            return false;
        }
        spots[count] = spot;
        count++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                // shift the next elements to the left
                for (int j = i; j < count - 1; j++) {
                    spots[j] = spots[j + 1];
                }
                spots[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    // returns null if there is no spot with this ID
    public ParkingSpot findById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                return spots[i];
            }
        }
        return null;
    }

    public double averagePrice() {
        if (isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += spots[i].getPricePerHour();
        }
        return sum / count;
    }

    public int countAvailable() {
        int available = 0;
        for (int i = 0; i < count; i++) {
            if (!spots[i].isOccupied()) {
                available++;
            }
        }
        return available;
    }

    public ParkingSpot[] getAvailableSpots() {
        ParkingSpot[] result = new ParkingSpot[countAvailable()];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (!spots[i].isOccupied()) {
                result[index] = spots[i];
                index++;
            }
        }
        return result;
    }

    public void printAll() {
        if (isEmpty()) {
            System.out.println("The parking lot is empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(spots[i]);
        }
    }
}
