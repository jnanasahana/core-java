class WatchDetails {

    // ----- Static String Variables -----
    static String watchBrand = "Titan";
    static String modelName = "Neo X";
    static String type = "Analog";
    static String color = "Black";
    static String material = "Stainless Steel";
    static String displayType = "Round";
    static String waterResistant = "Yes";
    static String warranty = "2 Years";
    static String price = "3000";
    static String strapType = "Leather";
    static String strapColor = "Brown";
    static String dialShape = "Circular";
    static String weight = "150g";
    static String country = "India";
    static String batteryType = "Quartz";

    public static void main(String[] args) {

        // ----- Local String Variables (Initialized) -----
        String watchBrand_local = "Titan";
        String modelName_local = "Neo X";
        String type_local = "Analog";
        String color_local = "Black";
        String material_local = "Stainless Steel";
        String displayType_local = "Round";
        String waterResistant_local = "Yes";
        String warranty_local = "2 Years";
        String price_local = "3000";
        String strapType_local = "Leather";
        String strapColor_local = "Brown";
        String dialShape_local = "Circular";
        String weight_local = "150g";
        String country_local = "India";
        String batteryType_local = "Quartz";

        // ----- Printing Local Values -----
        System.out.println("Watch Details (Local Variables):");
        System.out.println("Brand: " + watchBrand_local);
        System.out.println("Model: " + modelName_local);
        System.out.println("Type: " + type_local);
        System.out.println("Color: " + color_local);
        System.out.println("Material: " + material_local);
        System.out.println("Display Type: " + displayType_local);
        System.out.println("Water Resistant: " + waterResistant_local);
        System.out.println("Warranty: " + warranty_local);
        System.out.println("Price: " + price_local);
        System.out.println("Strap Type: " + strapType_local);
        System.out.println("Strap Color: " + strapColor_local);
        System.out.println("Dial Shape: " + dialShape_local);
        System.out.println("Weight: " + weight_local);
        System.out.println("Country: " + country_local);
        System.out.println("Battery Type: " + batteryType_local);

        System.out.println();

        // ----- Printing Static Values -----
        System.out.println("Watch Details (Static Variables):");
        System.out.println("Brand: " + WatchDetails.watchBrand);
        System.out.println("Model: " + WatchDetails.modelName);
        System.out.println("Type: " + WatchDetails.type);
        System.out.println("Color: " + WatchDetails.color);
        System.out.println("Material: " + WatchDetails.material);
        System.out.println("Display Type: " + WatchDetails.displayType);
        System.out.println("Water Resistant: " + WatchDetails.waterResistant);
        System.out.println("Warranty: " + WatchDetails.warranty);
        System.out.println("Price: " + WatchDetails.price);
        System.out.println("Strap Type: " + WatchDetails.strapType);
        System.out.println("Strap Color: " + WatchDetails.strapColor);
        System.out.println("Dial Shape: " + WatchDetails.dialShape);
        System.out.println("Weight: " + WatchDetails.weight);
        System.out.println("Country: " + WatchDetails.country);
        System.out.println("Battery Type: " + WatchDetails.batteryType);
    }
}
