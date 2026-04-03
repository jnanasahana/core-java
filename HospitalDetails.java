class HospitalDetails {

    // ----- 15 Static Variables (Initialized) -----
    static String hospitalName = "City Hospital";
    static String location = "Bangalore";
    static int totalBeds = 200;
    static int totalDoctors = 50;
    static int totalNurses = 100;
    static String hospitalType = "Multi-Speciality";
    static double consultationFee = 500.0;
    static boolean emergencyAvailable = true;
    static int icuBeds = 20;
    static String chiefDoctor = "Dr. Sharma";
    static int establishedYear = 1995;
    static double roomCharge = 3000.0;
    static String contactNumber = "0801234567";
    static String email = "info@cityhospital.com";
    static double rating = 4.5;

    public static void main(String[] args) {

        // ----- 15 Local Variables (Initialized) -----
        String hospitalName_local = "Metro Hospital";
        String location_local = "Mysore";
        int totalBeds_local = 150;
        int totalDoctors_local = 40;
        int totalNurses_local = 80;
        String hospitalType_local = "General";
        double consultationFee_local = 400.0;
        boolean emergencyAvailable_local = false;
        int icuBeds_local = 15;
        String chiefDoctor_local = "Dr. Rao";
        int establishedYear_local = 2005;
        double roomCharge_local = 2500.0;
        String contactNumber_local = "0812345678";
        String email_local = "info@metrohospital.com";
        double rating_local = 4.2;

        // ----- Printing Local Variables -----
        System.out.println("Hospital Details (Local Variables):");
        System.out.println("Name: " + hospitalName_local);
        System.out.println("Location: " + location_local);
        System.out.println("Total Beds: " + totalBeds_local);
        System.out.println("Total Doctors: " + totalDoctors_local);
        System.out.println("Total Nurses: " + totalNurses_local);
        System.out.println("Type: " + hospitalType_local);
        System.out.println("Consultation Fee: " + consultationFee_local);
        System.out.println("Emergency Available: " + emergencyAvailable_local);
        System.out.println("ICU Beds: " + icuBeds_local);
        System.out.println("Chief Doctor: " + chiefDoctor_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Room Charge: " + roomCharge_local);
        System.out.println("Contact Number: " + contactNumber_local);
        System.out.println("Email: " + email_local);
        System.out.println("Rating: " + rating_local);

        System.out.println();

        // ----- Printing Static Variables -----
        System.out.println("Hospital Details (Static Variables):");
        System.out.println("Name: " + HospitalDetails.hospitalName);
        System.out.println("Location: " + HospitalDetails.location);
        System.out.println("Total Beds: " + HospitalDetails.totalBeds);
        System.out.println("Total Doctors: " + HospitalDetails.totalDoctors);
        System.out.println("Total Nurses: " + HospitalDetails.totalNurses);
        System.out.println("Type: " + HospitalDetails.hospitalType);
        System.out.println("Consultation Fee: " + HospitalDetails.consultationFee);
        System.out.println("Emergency Available: " + HospitalDetails.emergencyAvailable);
        System.out.println("ICU Beds: " + HospitalDetails.icuBeds);
        System.out.println("Chief Doctor: " + HospitalDetails.chiefDoctor);
        System.out.println("Established Year: " + HospitalDetails.establishedYear);
        System.out.println("Room Charge: " + HospitalDetails.roomCharge);
        System.out.println("Contact Number: " + HospitalDetails.contactNumber);
        System.out.println("Email: " + HospitalDetails.email);
        System.out.println("Rating: " + HospitalDetails.rating);
    }
}
