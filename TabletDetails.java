class TabletDetails {

    // ----- 15 Static Variables (Initialized) -----
    static String brand = "Samsung";
    static int storage = 256;
    static double price = 75000.0;
    static double coverPrice = 2500.0;
    static String color = "Black";
    static double screenSize = 12.4;
    static int batteryCapacity = 10000;
    static String processor = "Snapdragon 8 Gen 2";
    static int ram = 8;
    static String operatingSystem = "Android";
    static boolean wifiSupport = true;
    static boolean bluetoothSupport = true;
    static int warrantyYears = 2;
    static String cameraQuality = "13MP";
    static double chargerPrice = 1500.0;

    public static void main(String[] args) {

        // ----- 15 Local Variables (Initialized) -----
        String brand_local = "Apple";
        int storage_local = 128;
        double price_local = 60000.0;
        double coverPrice_local = 2000.0;
        String color_local = "Silver";
        double screenSize_local = 11.0;
        int batteryCapacity_local = 8000;
        String processor_local = "M1 Chip";
        int ram_local = 8;
        String operatingSystem_local = "iPadOS";
        boolean wifiSupport_local = true;
        boolean bluetoothSupport_local = true;
        int warrantyYears_local = 1;
        String cameraQuality_local = "12MP";
        double chargerPrice_local = 1200.0;

        // ----- Printing Local Values -----
        System.out.println("Tablet Details (Local Variables):");
        System.out.println("Brand: " + brand_local);
        System.out.println("Storage: " + storage_local + " GB");
        System.out.println("Price: " + price_local);
        System.out.println("Cover Price: " + coverPrice_local);
        System.out.println("Color: " + color_local);
        System.out.println("Screen Size: " + screenSize_local + " inches");
        System.out.println("Battery: " + batteryCapacity_local + " mAh");
        System.out.println("Processor: " + processor_local);
        System.out.println("RAM: " + ram_local + " GB");
        System.out.println("OS: " + operatingSystem_local);
        System.out.println("WiFi Support: " + wifiSupport_local);
        System.out.println("Bluetooth Support: " + bluetoothSupport_local);
        System.out.println("Warranty: " + warrantyYears_local + " Years");
        System.out.println("Camera: " + cameraQuality_local);
        System.out.println("Charger Price: " + chargerPrice_local);

        System.out.println();

        // ----- Printing Static Values -----
        System.out.println("Tablet Details (Static Variables):");
        System.out.println("Brand: " + TabletDetails.brand);
        System.out.println("Storage: " + TabletDetails.storage + " GB");
        System.out.println("Price: " + TabletDetails.price);
        System.out.println("Cover Price: " + TabletDetails.coverPrice);
        System.out.println("Color: " + TabletDetails.color);
        System.out.println("Screen Size: " + TabletDetails.screenSize + " inches");
        System.out.println("Battery: " + TabletDetails.batteryCapacity + " mAh");
        System.out.println("Processor: " + TabletDetails.processor);
        System.out.println("RAM: " + TabletDetails.ram + " GB");
        System.out.println("OS: " + TabletDetails.operatingSystem);
        System.out.println("WiFi Support: " + TabletDetails.wifiSupport);
        System.out.println("Bluetooth Support: " + TabletDetails.bluetoothSupport);
        System.out.println("Warranty: " + TabletDetails.warrantyYears + " Years");
        System.out.println("Camera: " + TabletDetails.cameraQuality);
        System.out.println("Charger Price: " + TabletDetails.chargerPrice);
    }
}
