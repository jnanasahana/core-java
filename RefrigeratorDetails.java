class RefrigeratorDetails {

    // ----------- 15 Static Variables (Initialized) -----------
    static String brand = "Samsung";
    static int capacity = 300;
    static double price = 35000.0;
    static String color = "Silver";
    static int doors = 2;
    static boolean inverterTechnology = true;
    static double weight = 55.5;
    static String energyRating = "4 Star";
    static int warrantyYears = 5;
    static boolean frostFree = true;
    static String compressorType = "Digital Inverter";
    static double height = 165.0;
    static double width = 60.0;
    static double depth = 70.0;
    static String countryOfOrigin = "India";

    public static void main(String[] args) {

        // ----------- 15 Local Variables (Initialized) -----------
        String brand_local = "LG";
        int capacity_local = 260;
        double price_local = 28000.0;
        String color_local = "Red";
        int doors_local = 3;
        boolean inverterTechnology_local = false;
        double weight_local = 50.0;
        String energyRating_local = "3 Star";
        int warrantyYears_local = 3;
        boolean frostFree_local = false;
        String compressorType_local = "Normal";
        double height_local = 160.0;
        double width_local = 58.0;
        double depth_local = 68.0;
        String countryOfOrigin_local = "South Korea";

        // ----------- Printing Local Values -----------
        System.out.println("Refrigerator Details (Local Variables):");
        System.out.println("Brand: " + brand_local);
        System.out.println("Capacity: " + capacity_local);
        System.out.println("Price: " + price_local);
        System.out.println("Color: " + color_local);
        System.out.println("Doors: " + doors_local);
        System.out.println("Inverter Technology: " + inverterTechnology_local);
        System.out.println("Weight: " + weight_local);
        System.out.println("Energy Rating: " + energyRating_local);
        System.out.println("Warranty Years: " + warrantyYears_local);
        System.out.println("Frost Free: " + frostFree_local);
        System.out.println("Compressor Type: " + compressorType_local);
        System.out.println("Height: " + height_local);
        System.out.println("Width: " + width_local);
        System.out.println("Depth: " + depth_local);
        System.out.println("Country Of Origin: " + countryOfOrigin_local);

        System.out.println();

        // ----------- Printing Static Values -----------
        System.out.println("Refrigerator Details (Static Variables):");
        System.out.println("Brand: " + RefrigeratorDetails.brand);
        System.out.println("Capacity: " + RefrigeratorDetails.capacity);
        System.out.println("Price: " + RefrigeratorDetails.price);
        System.out.println("Color: " + RefrigeratorDetails.color);
        System.out.println("Doors: " + RefrigeratorDetails.doors);
        System.out.println("Inverter Technology: " + RefrigeratorDetails.inverterTechnology);
        System.out.println("Weight: " + RefrigeratorDetails.weight);
        System.out.println("Energy Rating: " + RefrigeratorDetails.energyRating);
        System.out.println("Warranty Years: " + RefrigeratorDetails.warrantyYears);
        System.out.println("Frost Free: " + RefrigeratorDetails.frostFree);
        System.out.println("Compressor Type: " + RefrigeratorDetails.compressorType);
        System.out.println("Height: " + RefrigeratorDetails.height);
        System.out.println("Width: " + RefrigeratorDetails.width);
        System.out.println("Depth: " + RefrigeratorDetails.depth);
        System.out.println("Country Of Origin: " + RefrigeratorDetails.countryOfOrigin);
    }
}
