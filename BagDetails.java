class BagDetails {

    // -------- 15 Static Variables (Initialized) --------
    static String brand = "Wildcraft";
    static String color = "Black";
    static String type = "Backpack";
    static int capacity = 30;
    static String material = "Polyester";
    static double price = 3000.0;
    static double chainPrice = 200.0;
    static int numberOfCompartments = 5;
    static boolean waterproof = true;
    static double weight = 0.9;
    static String warranty = "1 Year";
    static String zipType = "Metal";
    static String country = "India";
    static double discount = 10.0;
    static String style = "Casual";

    public static void main(String[] args) {

        // -------- 15 Local Variables (Initialized) --------
        String brand_local = "Skybags";
        String color_local = "Blue";
        String type_local = "Travel Bag";
        int capacity_local = 40;
        String material_local = "Nylon";
        double price_local = 2500.0;
        double chainPrice_local = 150.0;
        int numberOfCompartments_local = 4;
        boolean waterproof_local = false;
        double weight_local = 1.2;
        String warranty_local = "6 Months";
        String zipType_local = "Plastic";
        String country_local = "China";
        double discount_local = 5.0;
        String style_local = "Sport";

        // -------- Printing Local Values --------
        System.out.println("Bag Details (Local Variables):");
        System.out.println("Brand: " + brand_local);
        System.out.println("Color: " + color_local);
        System.out.println("Type: " + type_local);
        System.out.println("Capacity: " + capacity_local + " Liters");
        System.out.println("Material: " + material_local);
        System.out.println("Price: " + price_local);
        System.out.println("Chain Price: " + chainPrice_local);
        System.out.println("Compartments: " + numberOfCompartments_local);
        System.out.println("Waterproof: " + waterproof_local);
        System.out.println("Weight: " + weight_local + " kg");
        System.out.println("Warranty: " + warranty_local);
        System.out.println("Zip Type: " + zipType_local);
        System.out.println("Country: " + country_local);
        System.out.println("Discount: " + discount_local + "%");
        System.out.println("Style: " + style_local);

        System.out.println();

        // -------- Printing Static Values --------
        System.out.println("Bag Details (Static Variables):");
        System.out.println("Brand: " + BagDetails.brand);
        System.out.println("Color: " + BagDetails.color);
        System.out.println("Type: " + BagDetails.type);
        System.out.println("Capacity: " + BagDetails.capacity + " Liters");
        System.out.println("Material: " + BagDetails.material);
        System.out.println("Price: " + BagDetails.price);
        System.out.println("Chain Price: " + BagDetails.chainPrice);
        System.out.println("Compartments: " + BagDetails.numberOfCompartments);
        System.out.println("Waterproof: " + BagDetails.waterproof);
        System.out.println("Weight: " + BagDetails.weight + " kg");
        System.out.println("Warranty: " + BagDetails.warranty);
        System.out.println("Zip Type: " + BagDetails.zipType);
        System.out.println("Country: " + BagDetails.country);
        System.out.println("Discount: " + BagDetails.discount + "%");
        System.out.println("Style: " + BagDetails.style);
    }
}
