class MapRunner {

    public static void main(String[] args) {

        Map map = new Map();
        map.mapId = 1;
        map.mapType = "Google Map";

        Location loc = new Location();
        loc.placeName = "MG Road";
        loc.city = "Bangalore";

        // Object reference
        map.location = loc;

        map.getMapDetails();
    }
}