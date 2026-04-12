class Crop {

    int cropId;
    String cropName;
    String cropType;
    Season season;

    // Default constructor
    Crop() {
    }

    // Parameterized constructor
    Crop(int cropId, String cropName, String cropType, Season season) {
        this.cropId = cropId;
        this.cropName = cropName;
        this.cropType = cropType;
        this.season = season;
    }

    public void getCropDetails() {
        System.out.println("Crop Id: " + cropId);
        System.out.println("Crop Name: " + cropName);
        System.out.println("Crop Type: " + cropType);

        season.getSeasonDetails(); // no if condition
    }

    public boolean createSeason(Season season) {
        this.season = season;
        return true;
    }
}