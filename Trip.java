class Trip {

    String places[] = new String[13];
    int index;

    public boolean addplaces(String place) {

        boolean isAdded = false;

        if (index < places.length) {

            if (place != null && !place.isEmpty()) {
                places[index++] = place;
                isAdded = true;
            } else {
                System.out.println("Place is invalid");
            }

        } else {
            System.out.println("Trip is full...");
        }

        return isAdded;
    }

    public void getTripDetails() {
        for (String place : places) {
            System.out.println(place);
        }
    }
}