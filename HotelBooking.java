class HotelBooking {

    // ----- 15 Static Variables (Initialized in Class) -----
    static String hotelName = "Grand Palace Hotel";
    static String location = "Goa";
    static int establishedYear = 2008;
    static int totalRooms = 150;
    static int availableRooms = 40;
    static double roomPricePerNight = 5500.0;
    static boolean freeWifi = true;
    static boolean swimmingPool = true;
    static boolean gymFacility = true;
    static boolean restaurantAvailable = true;
    static String hotelEmail = "info@grandpalace.com";
    static String contactNumber = "0832-4567890";
    static double hotelRating = 4.7;
    static String hotelManager = "Mr. Sandeep Rao";
    static boolean airportPickup = true;

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String hotelName_local = "Sea View Resort";
        String location_local = "Mangalore";
        int establishedYear_local = 2015;
        int totalRooms_local = 100;
        int availableRooms_local = 25;
        double roomPricePerNight_local = 4200.0;
        boolean freeWifi_local = true;
        boolean swimmingPool_local = false;
        boolean gymFacility_local = true;
        boolean restaurantAvailable_local = true;
        String hotelEmail_local = "contact@seaview.com";
        String contactNumber_local = "0824-9876543";
        double hotelRating_local = 4.3;
        String hotelManager_local = "Ms. Kavya Shetty";
        boolean airportPickup_local = false;

        // ----- Printing Local Variables -----
        System.out.println("Hotel Details (Local Variables):");
        System.out.println("Hotel Name: " + hotelName_local);
        System.out.println("Location: " + location_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Total Rooms: " + totalRooms_local);
        System.out.println("Available Rooms: " + availableRooms_local);
        System.out.println("Room Price Per Night: " + roomPricePerNight_local);
        System.out.println("Free WiFi: " + freeWifi_local);
        System.out.println("Swimming Pool: " + swimmingPool_local);
        System.out.println("Gym Facility: " + gymFacility_local);
        System.out.println("Restaurant Available: " + restaurantAvailable_local);
        System.out.println("Hotel Email: " + hotelEmail_local);
        System.out.println("Contact Number: " + contactNumber_local);
        System.out.println("Hotel Rating: " + hotelRating_local);
        System.out.println("Hotel Manager: " + hotelManager_local);
        System.out.println("Airport Pickup: " + airportPickup_local);

        System.out.println();

        // ----- Printing Static Variables -----
        System.out.println("Hotel Details (Static Variables - Initialized in Class):");
        System.out.println("Hotel Name: " + HotelBooking.hotelName);
        System.out.println("Location: " + HotelBooking.location);
        System.out.println("Established Year: " + HotelBooking.establishedYear);
        System.out.println("Total Rooms: " + HotelBooking.totalRooms);
        System.out.println("Available Rooms: " + HotelBooking.availableRooms);
        System.out.println("Room Price Per Night: " + HotelBooking.roomPricePerNight);
        System.out.println("Free WiFi: " + HotelBooking.freeWifi);
        System.out.println("Swimming Pool: " + HotelBooking.swimmingPool);
        System.out.println("Gym Facility: " + HotelBooking.gymFacility);
        System.out.println("Restaurant Available: " + HotelBooking.restaurantAvailable);
        System.out.println("Hotel Email: " + HotelBooking.hotelEmail);
        System.out.println("Contact Number: " + HotelBooking.contactNumber);
        System.out.println("Hotel Rating: " + HotelBooking.hotelRating);
        System.out.println("Hotel Manager: " + HotelBooking.hotelManager);
        System.out.println("Airport Pickup: " + HotelBooking.airportPickup);
    }
}
