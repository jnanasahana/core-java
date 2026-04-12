class FoodStreet {

    int streetId;
    String streetName;
    String location;
    Stall stall;

    // Default constructor
    FoodStreet() {
    }

    // Parameterized constructor
    FoodStreet(int streetId, String streetName, String location, Stall stall) {
        this.streetId = streetId;
        this.streetName = streetName;
        this.location = location;
        this.stall = stall;
    }

    public void getFoodStreetDetails() {
        System.out.println("Street Id is: " + streetId);
        System.out.println("Street Name is: " + streetName);
        System.out.println("Location is: " + location);

        // No if condition (as you requested)
        stall.getStallDetails();
    }

    public boolean createStall(Stall stall) {
        this.stall = stall;
        return true;
    }
}