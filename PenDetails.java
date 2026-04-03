class PenDetails {

    // ----- 15 Static Variables (Initialized) -----
    static String brand = "Cello";
    static String type = "Ball Pen";
    static String inkColor = "Blue";
    static String bodyColor = "Black";
    static String material = "Plastic";
    static double price = 15.0;
    static double refillPrice = 5.0;
    static double weight = 10.5;
    static double length = 14.0;
    static boolean isRefillable = true;
    static String manufacturer = "Cello Pvt Ltd";
    static String country = "India";
    static int warrantyMonths = 6;
    static int packSize = 10;
    static double gripSize = 1.2;

    public static void main(String[] args) {

        // ----- 15 Local Variables (Initialized) -----
        String brand_local = "Reynolds";
        String type_local = "Gel Pen";
        String inkColor_local = "Black";
        String bodyColor_local = "Blue";
        String material_local = "Metal";
        double price_local = 20.0;
        double refillPrice_local = 10.0;
        double weight_local = 12.0;
        double length_local = 15.0;
        boolean isRefillable_local = true;
        String manufacturer_local = "Reynolds Pvt Ltd";
        String country_local = "USA";
        int warrantyMonths_local = 12;
        int packSize_local = 5;
        double gripSize_local = 1.5;

        // ----- Printing Local Variables -----
        System.out.println("Pen Details (Local Variables):");
        System.out.println("Brand: " + brand_local);
        System.out.println("Type: " + type_local);
        System.out.println("Ink Color: " + inkColor_local);
        System.out.println("Body Color: " + bodyColor_local);
        System.out.println("Material: " + material_local);
        System.out.println("Price: " + price_local);
        System.out.println("Refill Price: " + refillPrice_local);
        System.out.println("Weight: " + weight_local);
        System.out.println("Length: " + length_local);
        System.out.println("Refillable: " + isRefillable_local);
        System.out.println("Manufacturer: " + manufacturer_local);
        System.out.println("Country: " + country_local);
        System.out.println("Warranty (Months): " + warrantyMonths_local);
        System.out.println("Pack Size: " + packSize_local);
        System.out.println("Grip Size: " + gripSize_local);

        System.out.println();

        // ----- Printing Static Variables -----
        System.out.println("Pen Details (Static Variables):");
        System.out.println("Brand: " + PenDetails.brand);
        System.out.println("Type: " + PenDetails.type);
        System.out.println("Ink Color: " + PenDetails.inkColor);
        System.out.println("Body Color: " + PenDetails.bodyColor);
        System.out.println("Material: " + PenDetails.material);
        System.out.println("Price: " + PenDetails.price);
        System.out.println("Refill Price: " + PenDetails.refillPrice);
        System.out.println("Weight: " + PenDetails.weight);
        System.out.println("Length: " + PenDetails.length);
        System.out.println("Refillable: " + PenDetails.isRefillable);
        System.out.println("Manufacturer: " + PenDetails.manufacturer);
        System.out.println("Country: " + PenDetails.country);
        System.out.println("Warranty (Months): " + PenDetails.warrantyMonths);
        System.out.println("Pack Size: " + PenDetails.packSize);
        System.out.println("Grip Size: " + PenDetails.gripSize);
    }
}
