class ACDetails {

    // ----- 15 Static Variables (Initialized) -----
    static String brand = "LG";
    static String model = "DualCool";
    static int tonnage = 1;
    static int starRating = 5;
    static double price = 40000.0;
    static String color = "White";
    static String type = "Split";
    static int warrantyYears = 2;
    static double installationCharge = 1200.0;
    static String compressorType = "Inverter";
    static boolean wifiEnabled = true;
    static int coolingCapacity = 5000;
    static double annualPowerConsumption = 850.5;
    static String countryOfOrigin = "India";
    static String remoteType = "Smart Remote";

    public static void main(String[] args) {

        // ----- 15 Local Variables (Initialized) -----
        String brand_local = "Voltas";
        String model_local = "TurboCool";
        int tonnage_local = 2;
        int starRating_local = 3;
        double price_local = 45000.0;
        String color_local = "Silver";
        String type_local = "Window";
        int warrantyYears_local = 1;
        double installationCharge_local = 1500.0;
        String compressorType_local = "Non-Inverter";
        boolean wifiEnabled_local = false;
        int coolingCapacity_local = 6000;
        double annualPowerConsumption_local = 950.0;
        String countryOfOrigin_local = "China";
        String remoteType_local = "Basic Remote";

        // ----- Printing Local Values -----
        System.out.println("AC Details (Local Variables):");
        System.out.println("Brand: " + brand_local);
        System.out.println("Model: " + model_local);
        System.out.println("Tonnage: " + tonnage_local);
        System.out.println("Star Rating: " + starRating_local);
        System.out.println("Price: " + price_local);
        System.out.println("Color: " + color_local);
        System.out.println("Type: " + type_local);
        System.out.println("Warranty Years: " + warrantyYears_local);
        System.out.println("Installation Charge: " + installationCharge_local);
        System.out.println("Compressor Type: " + compressorType_local);
        System.out.println("WiFi Enabled: " + wifiEnabled_local);
        System.out.println("Cooling Capacity: " + coolingCapacity_local);
        System.out.println("Annual Power Consumption: " + annualPowerConsumption_local);
        System.out.println("Country Of Origin: " + countryOfOrigin_local);
        System.out.println("Remote Type: " + remoteType_local);

        System.out.println();

        // ----- Printing Static Values -----
        System.out.println("AC Details (Static Variables):");
        System.out.println("Brand: " + ACDetails.brand);
        System.out.println("Model: " + ACDetails.model);
        System.out.println("Tonnage: " + ACDetails.tonnage);
        System.out.println("Star Rating: " + ACDetails.starRating);
        System.out.println("Price: " + ACDetails.price);
        System.out.println("Color: " + ACDetails.color);
        System.out.println("Type: " + ACDetails.type);
        System.out.println("Warranty Years: " + ACDetails.warrantyYears);
        System.out.println("Installation Charge: " + ACDetails.installationCharge);
        System.out.println("Compressor Type: " + ACDetails.compressorType);
        System.out.println("WiFi Enabled: " + ACDetails.wifiEnabled);
        System.out.println("Cooling Capacity: " + ACDetails.coolingCapacity);
        System.out.println("Annual Power Consumption: " + ACDetails.annualPowerConsumption);
        System.out.println("Country Of Origin: " + ACDetails.countryOfOrigin);
        System.out.println("Remote Type: " + ACDetails.remoteType);
    }
}
