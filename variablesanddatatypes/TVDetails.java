class TVDetails {

    // ----- Static String Variables -----
	static String tvBrand = "Sony";
    static String screenSize = "55 Inches";
    static String resolution = "4K Ultra HD";
    static String displayType = "LED";
    static String soundOutput = "20W";
    static String hdmiPorts = "3 Ports";
    static String usbPorts = "2 Ports";
    static String smartTV = "Yes";
    static String operatingSystem = "Android";
    static String refreshRate = "120Hz";
    static String warranty = "2 Years";
    static String price = "75000";
    static String color = "Black";
    static String weight = "18 Kg";
    static String modelNumber = "XR-55A80L";
	
    public static void main(String[] args) {

        // ----- Local String Variables (Initialized) -----
        String tvBrand_local = "Sony";
        String screenSize_local = "55 Inches";
        String resolution_local = "4K Ultra HD";
        String displayType_local = "LED";
        String soundOutput_local = "20W";
        String hdmiPorts_local = "3 Ports";
        String usbPorts_local = "2 Ports";
        String smartTV_local = "Yes";
        String operatingSystem_local = "Android";
        String refreshRate_local = "120Hz";
        String warranty_local = "2 Years";
        String price_local = "75000";
        String color_local = "Black";
        String weight_local = "18 Kg";
        String modelNumber_local = "XR-55A80L";

        // ----- Printing Local Values -----
        System.out.println("TV Details (Local Variables):");
        System.out.println("Brand: " + tvBrand_local);
        System.out.println("Screen Size: " + screenSize_local);
        System.out.println("Resolution: " + resolution_local);
        System.out.println("Display Type: " + displayType_local);
        System.out.println("Sound Output: " + soundOutput_local);
        System.out.println("HDMI Ports: " + hdmiPorts_local);
        System.out.println("USB Ports: " + usbPorts_local);
        System.out.println("Smart TV: " + smartTV_local);
        System.out.println("Operating System: " + operatingSystem_local);
        System.out.println("Refresh Rate: " + refreshRate_local);
        System.out.println("Warranty: " + warranty_local);
        System.out.println("Price: " + price_local);
        System.out.println("Color: " + color_local);
        System.out.println("Weight: " + weight_local);
        System.out.println("Model Number: " + modelNumber_local);

        System.out.println();

        // ----- Printing Static Values (Default = null) -----
        System.out.println("TV Details (Static Variables):");
        System.out.println("Brand: " + TVDetails.tvBrand);
        System.out.println("Screen Size: " + TVDetails.screenSize);
        System.out.println("Resolution: " + TVDetails.resolution);
        System.out.println("Display Type: " + TVDetails.displayType);
        System.out.println("Sound Output: " + TVDetails.soundOutput);
        System.out.println("HDMI Ports: " + TVDetails.hdmiPorts);
        System.out.println("USB Ports: " + TVDetails.usbPorts);
        System.out.println("Smart TV: " + TVDetails.smartTV);
        System.out.println("Operating System: " + TVDetails.operatingSystem);
        System.out.println("Refresh Rate: " + TVDetails.refreshRate);
        System.out.println("Warranty: " + TVDetails.warranty);
        System.out.println("Price: " + TVDetails.price);
        System.out.println("Color: " + TVDetails.color);
        System.out.println("Weight: " + TVDetails.weight);
        System.out.println("Model Number: " + TVDetails.modelNumber);
    }
}
