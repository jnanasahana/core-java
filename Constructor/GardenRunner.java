class GardenRunner {

    public static void main(String[] args) {

        Garden g = new Garden();
        g.gardenId = 1;
        g.gardenLocation = "Mysore";
        g.gardenType = "Public";

        Flower f = new Flower();
        f.flowerName = "Rose";
        f.color = "Red";

        // Object reference
        g.flower = f;

        g.getGardenDetails();
    }
}