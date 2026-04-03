class UniversityDetails {

    static String universityName;
    static String location;
    static int totalStudents;
    static int totalDepartments;
    static String chancellorName;
    static int establishedYear;
    static double annualFee;
    static boolean hostelFacility;
    static int facultyCount;
    static String accreditation;
    static int libraryBooks;
    static boolean researchCenter;
    static String contactEmail;
    static String phoneNumber;
    static double campusArea;

    public static void main(String[] args) {

        String universityName_local = "VTU";
        String location_local = "Belagavi";
        int totalStudents_local = 50000;
        int totalDepartments_local = 25;
        String chancellorName_local = "Dr. XYZ";
        int establishedYear_local = 1998;
        double annualFee_local = 80000;
        boolean hostelFacility_local = true;
        int facultyCount_local = 2000;
        String accreditation_local = "NAAC A+";
        int libraryBooks_local = 200000;
        boolean researchCenter_local = true;
        String contactEmail_local = "info@vtu.ac.in";
        String phoneNumber_local = "0831-123456";
        double campusArea_local = 250.5;

        System.out.println("University Details (Local Variables):");
        System.out.println("University: " + universityName_local);
        System.out.println("Location: " + location_local);
        System.out.println("Students: " + totalStudents_local);
        System.out.println("Departments: " + totalDepartments_local);
        System.out.println("Chancellor: " + chancellorName_local);
        System.out.println("Established: " + establishedYear_local);
        System.out.println("Annual Fee: " + annualFee_local);
        System.out.println("Hostel Facility: " + hostelFacility_local);
        System.out.println("Faculty Count: " + facultyCount_local);
        System.out.println("Accreditation: " + accreditation_local);
        System.out.println("Library Books: " + libraryBooks_local);
        System.out.println("Research Center: " + researchCenter_local);
        System.out.println("Email: " + contactEmail_local);
        System.out.println("Phone: " + phoneNumber_local);
        System.out.println("Campus Area: " + campusArea_local);

        System.out.println();
        System.out.println("University Details (Static Variables):");
        System.out.println("University: " + UniversityDetails.universityName);
        System.out.println("Location: " + UniversityDetails.location);
        System.out.println("Students: " + UniversityDetails.totalStudents);
        System.out.println("Departments: " + UniversityDetails.totalDepartments);
        System.out.println("Chancellor: " + UniversityDetails.chancellorName);
        System.out.println("Established: " + UniversityDetails.establishedYear);
        System.out.println("Annual Fee: " + UniversityDetails.annualFee);
        System.out.println("Hostel Facility: " + UniversityDetails.hostelFacility);
        System.out.println("Faculty Count: " + UniversityDetails.facultyCount);
        System.out.println("Accreditation: " + UniversityDetails.accreditation);
        System.out.println("Library Books: " + UniversityDetails.libraryBooks);
        System.out.println("Research Center: " + UniversityDetails.researchCenter);
        System.out.println("Email: " + UniversityDetails.contactEmail);
        System.out.println("Phone: " + UniversityDetails.phoneNumber);
        System.out.println("Campus Area: " + UniversityDetails.campusArea);
    }
}
