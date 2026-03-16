class AirportDetails {

    static String airportName = "Kempegowda International Airport";
    static String city = "Bangalore";
    static int totalTerminals = 2;
    static int totalRunways = 2;
    static int totalFlightsPerDay = 500;
    static boolean internationalFlights = true;
    static String airportCode = "BLR";
    static int staffCount = 2000;
    static double annualPassengers = 33_000_000;
    static String directorName = "Mr. Rao";
    static int establishedYear = 2008;
    static boolean cargoFacility = true;
    static int parkingSlots = 1000;
    static String contactNumber = "080-66785555";
    static double ticketCounterFee = 150.0;

    public static void main(String[] args) {

        String airportName_local = "Kempegowda International Airport";
        String city_local = "Bangalore";
        int totalTerminals_local = 2;
        int totalRunways_local = 2;
        int totalFlightsPerDay_local = 500;
        boolean internationalFlights_local = true;
        String airportCode_local = "BLR";
        int staffCount_local = 2000;
        double annualPassengers_local = 33_000_000;
        String directorName_local = "Mr. Rao";
        int establishedYear_local = 2008;
        boolean cargoFacility_local = true;
        int parkingSlots_local = 1000;
        String contactNumber_local = "080-66785555";
        double ticketCounterFee_local = 150.0;

        System.out.println("Airport Details (Local Variables):");
        System.out.println("Airport Name: " + airportName_local);
        System.out.println("City: " + city_local);
        System.out.println("Total Terminals: " + totalTerminals_local);
        System.out.println("Total Runways: " + totalRunways_local);
        System.out.println("Flights Per Day: " + totalFlightsPerDay_local);
        System.out.println("International Flights: " + internationalFlights_local);
        System.out.println("Airport Code: " + airportCode_local);
        System.out.println("Staff Count: " + staffCount_local);
        System.out.println("Annual Passengers: " + annualPassengers_local);
        System.out.println("Director: " + directorName_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Cargo Facility: " + cargoFacility_local);
        System.out.println("Parking Slots: " + parkingSlots_local);
        System.out.println("Contact: " + contactNumber_local);
        System.out.println("Ticket Counter Fee: " + ticketCounterFee_local);

        System.out.println();
        System.out.println("Airport Details (Static Variables):");
        System.out.println("Airport Name: " + AirportDetails.airportName);
        System.out.println("City: " + AirportDetails.city);
        System.out.println("Total Terminals: " + AirportDetails.totalTerminals);
        System.out.println("Total Runways: " + AirportDetails.totalRunways);
        System.out.println("Flights Per Day: " + AirportDetails.totalFlightsPerDay);
        System.out.println("International Flights: " + AirportDetails.internationalFlights);
        System.out.println("Airport Code: " + AirportDetails.airportCode);
        System.out.println("Staff Count: " + AirportDetails.staffCount);
        System.out.println("Annual Passengers: " + AirportDetails.annualPassengers);
        System.out.println("Director: " + AirportDetails.directorName);
        System.out.println("Established Year: " + AirportDetails.establishedYear);
        System.out.println("Cargo Facility: " + AirportDetails.cargoFacility);
        System.out.println("Parking Slots: " + AirportDetails.parkingSlots);
        System.out.println("Contact: " + AirportDetails.contactNumber);
        System.out.println("Ticket Counter Fee: " + AirportDetails.ticketCounterFee);
    }
}
