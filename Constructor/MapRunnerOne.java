class MapRunnerOne {

    public static void main(String[] args) {

        Map map = new Map();
        map.mapId = 2;
        map.mapType = "Navigation Map";

        Location loc = new Location();
        loc.placeName = "Indiranagar";
        loc.city = "Bangalore";

        // Method injection
        map.createLocation(loc);

        map.getMapDetails();
    }
}