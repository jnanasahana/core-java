class SchoolManagement {

    // ----- 15 Static Variables (Initialized in Class) -----
    static String schoolName = "Green Valley Public School";
    static String principalName = "Dr. Meera Rao";
    static String location = "Bangalore";
    static int establishedYear = 1998;
    static int totalStudents = 2500;
    static int totalTeachers = 120;
    static int totalClassrooms = 80;
    static double annualFees = 45000.0;
    static String boardType = "CBSE";
    static boolean transportFacility = true;
    static boolean hostelFacility = false;
    static String schoolContact = "080-23456789";
    static String schoolEmail = "info@greenvalley.edu";
    static double schoolRating = 4.5;
    static String schoolCode = "GVPS2026";

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String schoolName_local = "Sunrise High School";
        String principalName_local = "Mr. Rajesh Kumar";
        String location_local = "Mysore";
        int establishedYear_local = 2005;
        int totalStudents_local = 1800;
        int totalTeachers_local = 95;
        int totalClassrooms_local = 60;
        double annualFees_local = 38000.0;
        String boardType_local = "State Board";
        boolean transportFacility_local = true;
        boolean hostelFacility_local = true;
        String schoolContact_local = "0821-1234567";
        String schoolEmail_local = "contact@sunrise.edu";
        double schoolRating_local = 4.2;
        String schoolCode_local = "SHS2026";

        // ----- Printing Local Variables -----
        System.out.println("School Details (Local Variables):");
        System.out.println("School Name: " + schoolName_local);
        System.out.println("Principal: " + principalName_local);
        System.out.println("Location: " + location_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Total Students: " + totalStudents_local);
        System.out.println("Total Teachers: " + totalTeachers_local);
        System.out.println("Total Classrooms: " + totalClassrooms_local);
        System.out.println("Annual Fees: " + annualFees_local);
        System.out.println("Board Type: " + boardType_local);
        System.out.println("Transport Facility: " + transportFacility_local);
        System.out.println("Hostel Facility: " + hostelFacility_local);
        System.out.println("Contact: " + schoolContact_local);
        System.out.println("Email: " + schoolEmail_local);
        System.out.println("School Rating: " + schoolRating_local);
        System.out.println("School Code: " + schoolCode_local);

        System.out.println();

        // ----- Printing Static Variables -----
        System.out.println("School Details (Static Variables - Initialized in Class):");
        System.out.println("School Name: " + SchoolManagement.schoolName);
        System.out.println("Principal: " + SchoolManagement.principalName);
        System.out.println("Location: " + SchoolManagement.location);
        System.out.println("Established Year: " + SchoolManagement.establishedYear);
        System.out.println("Total Students: " + SchoolManagement.totalStudents);
        System.out.println("Total Teachers: " + SchoolManagement.totalTeachers);
        System.out.println("Total Classrooms: " + SchoolManagement.totalClassrooms);
        System.out.println("Annual Fees: " + SchoolManagement.annualFees);
        System.out.println("Board Type: " + SchoolManagement.boardType);
        System.out.println("Transport Facility: " + SchoolManagement.transportFacility);
        System.out.println("Hostel Facility: " + SchoolManagement.hostelFacility);
        System.out.println("Contact: " + SchoolManagement.schoolContact);
        System.out.println("Email: " + SchoolManagement.schoolEmail);
        System.out.println("School Rating: " + SchoolManagement.schoolRating);
        System.out.println("School Code: " + SchoolManagement.schoolCode);
    }
}
