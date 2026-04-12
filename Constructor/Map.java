class Map {

    int mapId;
    String mapType;
    Location location;

    // Default constructor
    Map() {
    }

    // Constructor injection
    Map(int mapId, String mapType, Location location) {
        this.mapId = mapId;
        this.mapType = mapType;
        this.location = location;
    }

    public void getMapDetails() {
        System.out.println("Map Id: " + mapId);
        System.out.println("Map Type: " + mapType);

        if (location != null) {
            location.getLocationDetails();
        } else {
            System.out.println("No Location Assigned");
        }
    }

    // Method injection
    public boolean createLocation(Location location) {
        this.location = location;
        return true;
    }
}