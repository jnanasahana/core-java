class CropRunnerTwo {

    public static void main(String[] args) {

        Season s = new Season();
        s.seasonName = "Zaid";
        s.duration = 3;

        // Using constructor
        Crop crop = new Crop(3, "Watermelon", "Fruit", s);

        crop.getCropDetails();
    }
}