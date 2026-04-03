class GadgetDetails {

    // ----- 15 Static Variables -----
    static String laptopName;
    static String laptopBrand;
    static int ramSize;
    static int storageSize;
    static double laptopPrice;
    static String processor;
    static String operatingSystem;
    static double screenSize;
    static int batteryCapacity;
    static String graphicsCard;
    static double laptopWeight;
    static String laptopColor;
    static int warrantyYears;
    static boolean isTouchScreen;
    static double phonePrice;

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String laptopName_local = "Inspiron 15";
        String laptopBrand_local = "Dell";
        int ramSize_local = 16;
        int storageSize_local = 512;
        double laptopPrice_local = 65000.0;
        String processor_local = "Intel i7";
        String operatingSystem_local = "Windows 11";
        double screenSize_local = 15.6;
        int batteryCapacity_local = 6000;
        String graphicsCard_local = "NVIDIA GTX 1650";
        double laptopWeight_local = 1.8;
        String laptopColor_local = "Silver";
        int warrantyYears_local = 2;
        boolean isTouchScreen_local = false;
        double phonePrice_local = 15000.0;

        // ----- Printing Laptop Local Values -----
        System.out.println("Laptop Details (Local Variables):");
        System.out.println("Laptop Name: " + laptopName_local);
        System.out.println("Brand: " + laptopBrand_local);
        System.out.println("RAM Size: " + ramSize_local + " GB");
        System.out.println("Storage Size: " + storageSize_local + " GB");
        System.out.println("Price: " + laptopPrice_local);
        System.out.println("Processor: " + processor_local);
        System.out.println("Operating System: " + operatingSystem_local);
        System.out.println("Screen Size: " + screenSize_local + " inches");
        System.out.println("Battery Capacity: " + batteryCapacity_local + " mAh");
        System.out.println("Graphics Card: " + graphicsCard_local);
        System.out.println("Weight: " + laptopWeight_local + " kg");
        System.out.println("Color: " + laptopColor_local);
        System.out.println("Warranty: " + warrantyYears_local + " years");
        System.out.println("Touch Screen: " + isTouchScreen_local);

        System.out.println();

        // ----- Printing Static Example -----
        System.out.println("Smartphone Price (Local): " + phonePrice_local);
        System.out.println("Smartphone Price (Static): " + GadgetDetails.phonePrice);
    }
}
