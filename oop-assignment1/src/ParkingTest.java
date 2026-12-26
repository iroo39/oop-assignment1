public class ParkingTest {
    public static void main(String[] args) {
        // normal cases
        ParkingSpot spot = new ParkingSpot("A1", 1, 300);
        check("price is saved", spot.getPricePerHour() == 300);
        check("fee for 2 hours is 600", spot.calculateFee(2) == 600);
        check("free spot can be occupied", spot.occupy());
        check("taken spot cannot be occupied again", !spot.occupy());

        ParkingSpot other = new ParkingSpot("A2");
        check("second ID is bigger by 1", other.getId() == spot.getId() + 1);

        // boundary cases
        check("price 0 is accepted", new ParkingSpot("B1", 0, 0).getPricePerHour() == 0);
        check("max floor is accepted",
                new ParkingSpot("B2", ParkingSpot.MAX_FLOOR, 100).getFloor() == ParkingSpot.MAX_FLOOR);
        check("fee for 0 hours is 0", spot.calculateFee(0) == 0);

        ParkingLot lot = new ParkingLot(1);
        check("average of empty lot is 0", lot.averagePrice() == 0);
        check("remove from empty lot returns false", !lot.removeById(spot.getId()));
        check("spot is added", lot.add(spot));
        check("full lot rejects a new spot", !lot.add(other));

        // invalid cases
        try {
            new ParkingSpot("C1", 1, -1);
            check("negative price is rejected", false);
        } catch (IllegalArgumentException e) {
            check("negative price is rejected", true);
        }
        try {
            new ParkingSpot("C2", ParkingSpot.MAX_FLOOR + 1, 100);
            check("floor above max is rejected", false);
        } catch (IllegalArgumentException e) {
            check("floor above max is rejected", true);
        }
        try {
            new ParkingSpot("");
            check("empty code is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty code is rejected", true);
        }
        try {
            spot.calculateFee(-1);
            check("negative hours are rejected", false);
        } catch (IllegalArgumentException e) {
            check("negative hours are rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
