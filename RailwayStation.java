class RailwayStation {
    public String stationName;
    public String stationCode;
    public String city;
    public int totalPlatforms;
    public Platform platform; // Association (Has-A)

    public void showStationDetails() {
        System.out.println("--- Railway Station Information ---");
        System.out.println("Station: " + stationName + " (" + stationCode + ")");
        System.out.println("City: " + city);
        System.out.println("Total Capacity: " + totalPlatforms + " Platforms");
        if (platform != null) {
            System.out.println("--- Active Platform Management ---");
            platform.displayPlatformInfo();
        } else {
            System.out.println("No platform data currently assigned.");
        }
        System.out.println("-----------------------------------");
    }
}