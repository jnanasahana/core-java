class MapRunnerTwo {

    public static void main(String[] args) {

        Location loc = new Location();
        loc.placeName = "Whitefield";
        loc.city = "Bangalore";

        // Constructor injection
        Map map = new Map(3, "Satellite Map", loc);

        map.getMapDetails();
    }
}