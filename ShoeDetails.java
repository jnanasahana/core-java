class ShoeDetails {

    // ----- 15 Static Variables (Initialized) -----
    static String shoeBrand = "Adidas";
    static String shoeType = "Running";
    static String shoeColor = "Black";
    static int size = 10;
    static double shoePrice = 5500.0;
    static String material = "Leather";
    static boolean isWaterproof = true;
    static double lacePrice = 150.0;
    static String soleType = "Rubber";
    static double weight = 0.8;
    static String gender = "Men";
    static int warrantyMonths = 6;
    static String country = "India";
    static double discount = 10.0;
    static double rating = 4.5;

    public static void main(String[] args) {

        // ----- 15 Local Variables (Initialized) -----
        String shoeBrand_local = "Nike";
        String shoeType_local = "Casual";
        String shoeColor_local = "White";
        int size_local = 9;
        double shoePrice_local = 4500.0;
        String material_local = "Mesh";
        boolean isWaterproof_local = false;
        double lacePrice_local = 200.0;
        String soleType_local = "Foam";
        double weight_local = 0.7;
        String gender_local = "Women";
        int warrantyMonths_local = 3;
        String country_local = "USA";
        double discount_local = 5.0;
        double rating_local = 4.2;

        // ----- Printing Local Values -----
        System.out.println("Shoe Details (Local Variables):");
        System.out.println("Brand: " + shoeBrand_local);
        System.out.println("Type: " + shoeType_local);
        System.out.println("Color: " + shoeColor_local);
        System.out.println("Size: " + size_local);
        System.out.println("Price: " + shoePrice_local);
        System.out.println("Material: " + material_local);
        System.out.println("Waterproof: " + isWaterproof_local);
        System.out.println("Lace Price: " + lacePrice_local);
        System.out.println("Sole Type: " + soleType_local);
        System.out.println("Weight: " + weight_local);
        System.out.println("Gender: " + gender_local);
        System.out.println("Warranty (Months): " + warrantyMonths_local);
        System.out.println("Country: " + country_local);
        System.out.println("Discount: " + discount_local);
        System.out.println("Rating: " + rating_local);

        System.out.println();

        // ----- Printing Static Values -----
        System.out.println("Shoe Details (Static Variables):");
        System.out.println("Brand: " + ShoeDetails.shoeBrand);
        System.out.println("Type: " + ShoeDetails.shoeType);
        System.out.println("Color: " + ShoeDetails.shoeColor);
        System.out.println("Size: " + ShoeDetails.size);
        System.out.println("Price: " + ShoeDetails.shoePrice);
        System.out.println("Material: " + ShoeDetails.material);
        System.out.println("Waterproof: " + ShoeDetails.isWaterproof);
        System.out.println("Lace Price: " + ShoeDetails.lacePrice);
        System.out.println("Sole Type: " + ShoeDetails.soleType);
        System.out.println("Weight: " + ShoeDetails.weight);
        System.out.println("Gender: " + ShoeDetails.gender);
        System.out.println("Warranty (Months): " + ShoeDetails.warrantyMonths);
        System.out.println("Country: " + ShoeDetails.country);
        System.out.println("Discount: " + ShoeDetails.discount);
        System.out.println("Rating: " + ShoeDetails.rating);
    }
}
