public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(3);

        System.out.println("=== Empty lot ===");
        lot.printAll();
        System.out.println("Is empty: " + lot.isEmpty());
        System.out.println("Average price: " + lot.averagePrice());

        ParkingSpot first = new ParkingSpot("A1", 1, 300);
        ParkingSpot second = new ParkingSpot("A2", 2, 500);
        ParkingSpot third = new ParkingSpot("B1");

        System.out.println("\n=== Adding spots ===");
        System.out.println("Add A1: " + lot.add(first));
        System.out.println("Add A2: " + lot.add(second));
        System.out.println("Add B1: " + lot.add(third));
        System.out.println("Is full: " + lot.isFull());
        System.out.println("Add C1 to a full lot: " + lot.add(new ParkingSpot("C1")));
        System.out.println("Number of spots: " + lot.getCount());
        lot.printAll();

        System.out.println("\n=== Getters ===");
        System.out.println("ID: " + first.getId());
        System.out.println("Code: " + first.getCode());
        System.out.println("Floor: " + first.getFloor());
        System.out.println("Price per hour: " + first.getPricePerHour());
        System.out.println("Is occupied: " + first.isOccupied());

        System.out.println("\n=== Behaviour methods ===");
        System.out.println("Occupy A1: " + first.occupy());
        System.out.println("Occupy A1 again: " + first.occupy());
        System.out.println("Fee for A1, 3 hours: " + first.calculateFee(3));
        second.applyDiscount(10);
        System.out.println("A2 price after 10% discount: " + second.getPricePerHour());
        third.setPricePerHour(250);
        System.out.println("B1 new price: " + third.getPricePerHour());

        System.out.println("\n=== Statistics and filter ===");
        System.out.println("Average price: " + lot.averagePrice());
        System.out.println("Available spots: " + lot.countAvailable());
        for (ParkingSpot spot : lot.getAvailableSpots()) {
            System.out.println(spot);
        }
        System.out.println("Release A1: " + first.release());
        System.out.println("Release A1 again: " + first.release());

        System.out.println("\n=== Search and remove ===");
        System.out.println("Find A2 by ID: " + lot.findById(second.getId()));
        System.out.println("Find ID 100: " + lot.findById(100));
        System.out.println("Remove A2: " + lot.removeById(second.getId()));
        System.out.println("Remove ID 100: " + lot.removeById(100));
        lot.printAll();

        System.out.println("\n=== Validation ===");
        try {
            new ParkingSpot("D1", 1, -50);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            first.applyDiscount(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("The program continues working");
    }
}
