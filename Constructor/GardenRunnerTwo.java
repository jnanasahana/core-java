class GardenRunnerTwo {

    public static void main(String[] args) {

        Flower f = new Flower();
        f.flowerName = "Lotus";
        f.color = "Pink";

        // Constructor
        Garden g = new Garden(3, "Ooty", "Botanical", f);

        g.getGardenDetails();
    }
}