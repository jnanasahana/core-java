class HotelManagement {

    // ----- 15 Static Variables -----
    static String hotelName;
    static String location;
    static int totalRooms;
    static int availableRooms;
    static String managerName;
    static double roomPricePerNight;
    static boolean swimmingPool;
    static boolean gymFacility;
    static boolean restaurantAvailable;
    static int totalStaff;
    static int establishedYear;
    static String contactNumber;
    static String email;
    static double annualRevenue;
    static boolean parkingFacility;

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String hotelName_local = "Grand Palace Hotel";
        String location_local = "MG Road";
        int totalRooms_local = 200;
        int availableRooms_local = 45;
        String managerName_local = "Ms. Priya";
        double roomPricePerNight_local = 4500;
        boolean swimmingPool_local = true;
        boolean gymFacility_local = true;
        boolean restaurantAvailable_local = true;
        int totalStaff_local = 150;
        int establishedYear_local = 2008;
        String contactNumber_local = "080-55667788";
        String email_local = "info@grandpalace.com";
        double annualRevenue_local = 120000000;
        boolean parkingFacility_local = true;

        System.out.println("Hotel Details (Local Variables):");
        System.out.println("Hotel Name: " + hotelName_local);
        System.out.println("Location: " + location_local);
        System.out.println("Total Rooms: " + totalRooms_local);
        System.out.println("Available Rooms: " + availableRooms_local);
        System.out.println("Manager: " + managerName_local);
        System.out.println("Room Price/Night: " + roomPricePerNight_local);
        System.out.println("Swimming Pool: " + swimmingPool_local);
        System.out.println("Gym Facility: " + gymFacility_local);
        System.out.println("Restaurant Available: " + restaurantAvailable_local);
        System.out.println("Total Staff: " + totalStaff_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Contact: " + contactNumber_local);
        System.out.println("Email: " + email_local);
        System.out.println("Annual Revenue: " + annualRevenue_local);
        System.out.println("Parking Facility: " + parkingFacility_local);

        System.out.println();

        System.out.println("Hotel Details (Static Variables):");
        System.out.println("Hotel Name: " + HotelManagement.hotelName);
        System.out.println("Location: " + HotelManagement.location);
        System.out.println("Total Rooms: " + HotelManagement.totalRooms);
        System.out.println("Available Rooms: " + HotelManagement.availableRooms);
        System.out.println("Manager: " + HotelManagement.managerName);
        System.out.println("Room Price/Night: " + HotelManagement.roomPricePerNight);
        System.out.println("Swimming Pool: " + HotelManagement.swimmingPool);
        System.out.println("Gym Facility: " + HotelManagement.gymFacility);
        System.out.println("Restaurant Available: " + HotelManagement.restaurantAvailable);
        System.out.println("Total Staff: " + HotelManagement.totalStaff);
        System.out.println("Established Year: " + HotelManagement.establishedYear);
        System.out.println("Contact: " + HotelManagement.contactNumber);
        System.out.println("Email: " + HotelManagement.email);
        System.out.println("Annual Revenue: " + HotelManagement.annualRevenue);
        System.out.println("Parking Facility: " + HotelManagement.parkingFacility);
    }
}
