class GardenRunnerOne {

    public static void main(String[] args) {

        Garden g = new Garden();
        g.gardenId = 2;
        g.gardenLocation = "Bangalore";
        g.gardenType = "Private";

        Flower f = new Flower();
        f.flowerName = "Lily";
        f.color = "White";

        // Method
        g.createFlower(f);

        g.getGardenDetails();
    }
}