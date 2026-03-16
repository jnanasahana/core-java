class EducationDetails {

    // ---------- Student Static Variables ----------
    static String studentName = "Rahul";
    static int studentAge = 20;
    static String studentDepartment = "Computer Science";
    static String collegeName = "ABC College";
    static String universityName = "VTU";
    static String courseName = "B.E";
    static double courseFee = 35000.0;
    static String grade = "A";
    static long mobileNumber = 9876543210L;
    static String email = "rahul@gmail.com";
    static String address = "Bangalore";
    static int yearOfStudy = 3;
    static double attendancePercentage = 88.5;
    static String bloodGroup = "O+";
    static String nationality = "Indian";

    public static void main(String[] args) {

        // ---------- Student Local Variables ----------
        String studentName_local = "Rahul";
        int studentAge_local = 20;
        String studentDepartment_local = "Computer Science";
        String collegeName_local = "ABC College";
        String universityName_local = "VTU";
        String courseName_local = "B.E";
        double courseFee_local = 35000.0;
        String grade_local = "A";
        long mobileNumber_local = 9876543210L;
        String email_local = "rahul@gmail.com";
        String address_local = "Bangalore";
        int yearOfStudy_local = 3;
        double attendancePercentage_local = 88.5;
        String bloodGroup_local = "O+";
        String nationality_local = "Indian";

        // ---------- Printing Local Variables ----------
        System.out.println("Student Details (Local Variables):");
        System.out.println("Name: " + studentName_local);
        System.out.println("Age: " + studentAge_local);
        System.out.println("Department: " + studentDepartment_local);
        System.out.println("College: " + collegeName_local);
        System.out.println("University: " + universityName_local);
        System.out.println("Course: " + courseName_local);
        System.out.println("Course Fee: " + courseFee_local);
        System.out.println("Grade: " + grade_local);
        System.out.println("Mobile: " + mobileNumber_local);
        System.out.println("Email: " + email_local);
        System.out.println("Address: " + address_local);
        System.out.println("Year of Study: " + yearOfStudy_local);
        System.out.println("Attendance: " + attendancePercentage_local);
        System.out.println("Blood Group: " + bloodGroup_local);
        System.out.println("Nationality: " + nationality_local);

        System.out.println();

        // ---------- Printing Static Variables ----------
        System.out.println("Student Details (Static Variables - Default Values):");
        System.out.println("Name: " + EducationDetails.studentName);
        System.out.println("Age: " + EducationDetails.studentAge);
        System.out.println("Department: " + EducationDetails.studentDepartment);
        System.out.println("College: " + EducationDetails.collegeName);
        System.out.println("University: " + EducationDetails.universityName);
        System.out.println("Course: " + EducationDetails.courseName);
        System.out.println("Course Fee: " + EducationDetails.courseFee);
        System.out.println("Grade: " + EducationDetails.grade);
        System.out.println("Mobile: " + EducationDetails.mobileNumber);
        System.out.println("Email: " + EducationDetails.email);
        System.out.println("Address: " + EducationDetails.address);
        System.out.println("Year of Study: " + EducationDetails.yearOfStudy);
        System.out.println("Attendance: " + EducationDetails.attendancePercentage);
        System.out.println("Blood Group: " + EducationDetails.bloodGroup);
        System.out.println("Nationality: " + EducationDetails.nationality);
    }
}
