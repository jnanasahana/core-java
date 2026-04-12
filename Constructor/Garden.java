class Garden {

    int gardenId;
    String gardenLocation;
    String gardenType;
    Flower flower;

    // Default constructor
    Garden() {
    }

    // Constructor Injection
    Garden(int gardenId, String gardenLocation, String gardenType, Flower flower) {
        this.gardenId = gardenId;
        this.gardenLocation = gardenLocation;
        this.gardenType = gardenType;
        this.flower = flower;
    }

    public void getGardenDetails() {
        System.out.println("Garden Id: " + gardenId);
        System.out.println("Garden Location: " + gardenLocation);
        System.out.println("Garden Type: " + gardenType);

        // No if condition
        flower.getFlowerDetails();
    }

    // Method Injection
    public boolean createFlower(Flower flower) {
        this.flower = flower;
        return true;
    }
}