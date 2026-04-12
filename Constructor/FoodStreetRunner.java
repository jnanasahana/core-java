class FoodStreetRunner {

    public static void main(String[] args) {

        FoodStreet fs = new FoodStreet();
        fs.streetId = 1;
        fs.streetName = "VV Puram";
        fs.location = "Bangalore";

        Stall s = new Stall();
        s.stallId = 101;
        s.stallName = "Dosa Corner";

        // Direct object reference
        fs.stall = s;

        fs.getFoodStreetDetails();
    }
}