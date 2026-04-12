class FoodStreetRunnerTwo {

    public static void main(String[] args) {

        Stall s = new Stall();
        s.stallId = 103;
        s.stallName = "Juice Point";

        // Using constructor
        FoodStreet fs = new FoodStreet(3, "Jayanagar", "Bangalore", s);

        fs.getFoodStreetDetails();
    }
}