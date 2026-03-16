class CarShowroom {

    // ----- Static Variables -----
    static String showroomName = "Speed Motors";
    static String ownerName = "Rakesh Sharma";
    static String location = "Mumbai";
    static int totalCarsAvailable = 120;
    static int totalEmployees = 45;
    static double annualRevenue = 750000000;
    static String topSellingBrand = "Toyota";
    static String contactNumber = "9876543210";
    static String email = "info@speedmotors.com";
    static int establishedYear = 2010;
    static boolean financeAvailable = true;
    static boolean insuranceAvailable = true;
    static double showroomRating = 4.6;
    static String licenseNumber;
    static int serviceBays = 10;

    public static void main(String[] args) {

        // -----Local Variables -----
        String showroomName_local = "Speed Motors";
        String ownerName_local = "Rakesh Sharma";
        String location_local = "Mumbai";
        int totalCarsAvailable_local = 120;
        int totalEmployees_local = 45;
        double annualRevenue_local = 750000000;
        String topSellingBrand_local = "Toyota";
        String contactNumber_local = "9876543210";
        String email_local = "info@speedmotors.com";
        int establishedYear_local = 2010;
        boolean financeAvailable_local = true;
        boolean insuranceAvailable_local = true;
        double showroomRating_local = 4.6;
        String licenseNumber_local = "CS-2021-890";
        int serviceBays_local = 10;

        // ----- Printing Local Variables -----
        System.out.println("Car Showroom Details (Local Variables):");
        System.out.println("Showroom Name: " + showroomName_local);
        System.out.println("Owner Name: " + ownerName_local);
        System.out.println("Location: " + location_local);
        System.out.println("Total Cars Available: " + totalCarsAvailable_local);
        System.out.println("Total Employees: " + totalEmployees_local);
        System.out.println("Annual Revenue: " + annualRevenue_local);
        System.out.println("Top Selling Brand: " + topSellingBrand_local);
        System.out.println("Contact Number: " + contactNumber_local);
        System.out.println("Email: " + email_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Finance Available: " + financeAvailable_local);
        System.out.println("Insurance Available: " + insuranceAvailable_local);
        System.out.println("Showroom Rating: " + showroomRating_local);
        System.out.println("License Number: " + licenseNumber_local);
        System.out.println("Service Bays: " + serviceBays_local);

        System.out.println();

        // ----- Printing Static Variables -----
        System.out.println("Car Showroom Details (Static Variables):");
        System.out.println("Showroom Name: " + CarShowroom.showroomName);
        System.out.println("Owner Name: " + CarShowroom.ownerName);
        System.out.println("Location: " + CarShowroom.location);
        System.out.println("Total Cars Available: " + CarShowroom.totalCarsAvailable);
        System.out.println("Total Employees: " + CarShowroom.totalEmployees);
        System.out.println("Annual Revenue: " + CarShowroom.annualRevenue);
        System.out.println("Top Selling Brand: " + CarShowroom.topSellingBrand);
        System.out.println("Contact Number: " + CarShowroom.contactNumber);
        System.out.println("Email: " + CarShowroom.email);
        System.out.println("Established Year: " + CarShowroom.establishedYear);
        System.out.println("Finance Available: " + CarShowroom.financeAvailable);
        System.out.println("Insurance Available: " + CarShowroom.insuranceAvailable);
        System.out.println("Showroom Rating: " + CarShowroom.showroomRating);
        System.out.println("License Number: " + CarShowroom.licenseNumber);
        System.out.println("Service Bays: " + CarShowroom.serviceBays);
    }
}
