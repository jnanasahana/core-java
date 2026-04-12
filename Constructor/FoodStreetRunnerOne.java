class FoodStreetRunnerOne {

    public static void main(String[] args) {

        FoodStreet fs = new FoodStreet();
        fs.streetId = 2;
        fs.streetName = "Indiranagar";
        fs.location = "Bangalore";

        Stall s = new Stall();
        s.stallId = 102;
        s.stallName = "Chat Center";

        // Using method
        fs.createStall(s);

        fs.getFoodStreetDetails();
    }
}