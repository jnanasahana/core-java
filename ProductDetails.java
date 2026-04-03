class ProductDetails {

    // ----- 15 Static Variables -----
    static String productName;
    static String brand;
    static String colour;
    static int capacity;
    static String material;
    static double bottlePrice;
    static double headsetPrice;
    static String manufacturer;
    static int warrantyYears;
    static double discount;
    static String countryOfOrigin;
    static double weight;
    static String modelNumber;
    static boolean isAvailable;
    static double rating;

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String productName_local = "Water Bottle";
        String brand_local = "Milton";
        String colour_local = "Silver";
        int capacity_local = 1000;
        String material_local = "Steel";
        double bottlePrice_local = 499.0;
        double headsetPrice_local = 90.0;
        String manufacturer_local = "Milton Industries";
        int warrantyYears_local = 2;
        double discount_local = 10.5;
        String countryOfOrigin_local = "India";
        double weight_local = 0.5;
        String modelNumber_local = "WB2026";
        boolean isAvailable_local = true;
        double rating_local = 4.5;

        // ----- Printing Local Values -----
        System.out.println("Product Details (Local Variables):");
        System.out.println("Product Name: " + productName_local);
        System.out.println("Brand: " + brand_local);
        System.out.println("Colour: " + colour_local);
        System.out.println("Capacity: " + capacity_local);
        System.out.println("Material: " + material_local);
        System.out.println("Bottle Price: " + bottlePrice_local);
        System.out.println("Headset Price: " + headsetPrice_local);
        System.out.println("Manufacturer: " + manufacturer_local);
        System.out.println("Warranty Years: " + warrantyYears_local);
        System.out.println("Discount: " + discount_local + "%");
        System.out.println("Country Of Origin: " + countryOfOrigin_local);
        System.out.println("Weight: " + weight_local + " kg");
        System.out.println("Model Number: " + modelNumber_local);
        System.out.println("Available: " + isAvailable_local);
        System.out.println("Rating: " + rating_local);

        System.out.println();

        // ----- Printing Static Values -----
        System.out.println("Product Details (Static Variables):");
        System.out.println("Product Name: " + ProductDetails.productName);
        System.out.println("Brand: " + ProductDetails.brand);
        System.out.println("Colour: " + ProductDetails.colour);
        System.out.println("Capacity: " + ProductDetails.capacity);
        System.out.println("Material: " + ProductDetails.material);
        System.out.println("Bottle Price: " + ProductDetails.bottlePrice);
        System.out.println("Headset Price: " + ProductDetails.headsetPrice);
        System.out.println("Manufacturer: " + ProductDetails.manufacturer);
        System.out.println("Warranty Years: " + ProductDetails.warrantyYears);
        System.out.println("Discount: " + ProductDetails.discount);
        System.out.println("Country Of Origin: " + ProductDetails.countryOfOrigin);
        System.out.println("Weight: " + ProductDetails.weight);
        System.out.println("Model Number: " + ProductDetails.modelNumber);
        System.out.println("Available: " + ProductDetails.isAvailable);
        System.out.println("Rating: " + ProductDetails.rating);
    }
}
