class CropRunner {

    public static void main(String[] args) {

        Crop crop = new Crop();
        crop.cropId = 1;
        crop.cropName = "Rice";
        crop.cropType = "Food";

        Season s = new Season();
        s.seasonName = "Kharif";
        s.duration = 4;

        // Direct object reference
        crop.season = s;

        crop.getCropDetails();
    }
}