class GadgetDetails {

    // ----- Static Variables -----
	static String laptopName = "Inspiron 15";
    static String laptopBrand = "Dell";
    static int ramSize = 16;
    static int storageSize = 512;
    static double laptopPrice = 65000.0;
    static String processor = "Intel i7";
    static String operatingSystem = "Windows 11";
    static double screenSize = 15.6;
    static int batteryCapacity = 6000;
    static String graphicsCard = "NVIDIA GTX 1650";
    static double laptopWeight = 1.8;
    static String laptopColor = "Silver";
    static int warrantyYears = 2;
    static boolean isTouchScreen = false;
    static double phonePrice = 15000.0;

    public static void main(String[] args) {

        // ----- Local Variables -----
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
