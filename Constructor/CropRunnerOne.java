class CropRunnerOne {

    public static void main(String[] args) {

        Crop crop = new Crop();
        crop.cropId = 2;
        crop.cropName = "Wheat";
        crop.cropType = "Food";

        Season s = new Season();
        s.seasonName = "Rabi";
        s.duration = 5;

        // Using method
        crop.createSeason(s);

        crop.getCropDetails();
    }
}