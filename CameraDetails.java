class CameraDetails {

    // -------- 15 Static Variables (Initialized) --------
    static String cameraBrand = "Nikon";
    static String cameraModel = "D7500";
    static int megapixels = 20;
    static double cameraPrice = 55000.0;
    static String lensType = "Prime";
    static double lensPrice = 18000.0;
    static String sensorType = "CMOS";
    static int batteryCapacity = 1900;
    static String color = "Black";
    static boolean wifiEnabled = true;
    static boolean bluetoothEnabled = true;
    static String videoQuality = "4K";
    static int warrantyYears = 2;
    static double weight = 720.5;
    static String countryOfOrigin = "Japan";

    public static void main(String[] args) {

        // -------- 15 Local Variables (Initialized) --------
        String cameraBrand_local = "Canon";
        String cameraModel_local = "EOS 1500D";
        int megapixels_local = 24;
        double cameraPrice_local = 45000.0;
        String lensType_local = "Zoom";
        double lensPrice_local = 15000.0;
        String sensorType_local = "CCD";
        int batteryCapacity_local = 1800;
        String color_local = "Silver";
        boolean wifiEnabled_local = false;
        boolean bluetoothEnabled_local = false;
        String videoQuality_local = "Full HD";
        int warrantyYears_local = 1;
        double weight_local = 680.0;
        String countryOfOrigin_local = "India";

        // -------- Printing Local Values --------
        System.out.println("Camera Details (Local Variables):");
        System.out.println("Brand: " + cameraBrand_local);
        System.out.println("Model: " + cameraModel_local);
        System.out.println("Megapixels: " + megapixels_local);
        System.out.println("Price: " + cameraPrice_local);
        System.out.println("Lens Type: " + lensType_local);
        System.out.println("Lens Price: " + lensPrice_local);
        System.out.println("Sensor Type: " + sensorType_local);
        System.out.println("Battery Capacity: " + batteryCapacity_local);
        System.out.println("Color: " + color_local);
        System.out.println("WiFi Enabled: " + wifiEnabled_local);
        System.out.println("Bluetooth Enabled: " + bluetoothEnabled_local);
        System.out.println("Video Quality: " + videoQuality_local);
        System.out.println("Warranty Years: " + warrantyYears_local);
        System.out.println("Weight: " + weight_local);
        System.out.println("Country Of Origin: " + countryOfOrigin_local);

        System.out.println();

        // -------- Printing Static Values --------
        System.out.println("Camera Details (Static Variables):");
        System.out.println("Brand: " + CameraDetails.cameraBrand);
        System.out.println("Model: " + CameraDetails.cameraModel);
        System.out.println("Megapixels: " + CameraDetails.megapixels);
        System.out.println("Price: " + CameraDetails.cameraPrice);
        System.out.println("Lens Type: " + CameraDetails.lensType);
        System.out.println("Lens Price: " + CameraDetails.lensPrice);
        System.out.println("Sensor Type: " + CameraDetails.sensorType);
        System.out.println("Battery Capacity: " + CameraDetails.batteryCapacity);
        System.out.println("Color: " + CameraDetails.color);
        System.out.println("WiFi Enabled: " + CameraDetails.wifiEnabled);
        System.out.println("Bluetooth Enabled: " + CameraDetails.bluetoothEnabled);
        System.out.println("Video Quality: " + CameraDetails.videoQuality);
        System.out.println("Warranty Years: " + CameraDetails.warrantyYears);
        System.out.println("Weight: " + CameraDetails.weight);
        System.out.println("Country Of Origin: " + CameraDetails.countryOfOrigin);
    }
}
