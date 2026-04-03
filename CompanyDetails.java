class CompanyDetails {

    // ----------- 15 Static Variables (Initialized) -----------
    static String employeeName = "Arjun";
    static int employeeId = 101;
    static double salary = 50000.0;
    static String department = "IT";
    static String designation = "Software Engineer";
    static int experience = 5;
    static String email = "arjun@company.com";
    static long phoneNumber = 9876543210L;
    static String companyName = "Infosys";
    static String companyLocation = "Bangalore";
    static int companyStrength = 50000;
    static double bonus = 10000.0;
    static String projectName = "AI Project";
    static String managerName = "Suresh";
    static boolean isPermanent = true;

    public static void main(String[] args) {

        // ----------- 15 Local Variables (Initialized) -----------
        String employeeName_local = "Ravi";
        int employeeId_local = 202;
        double salary_local = 60000.0;
        String department_local = "HR";
        String designation_local = "HR Manager";
        int experience_local = 8;
        String email_local = "ravi@company.com";
        long phoneNumber_local = 9123456780L;
        String companyName_local = "TCS";
        String companyLocation_local = "Hyderabad";
        int companyStrength_local = 60000;
        double bonus_local = 15000.0;
        String projectName_local = "Cloud Project";
        String managerName_local = "Ramesh";
        boolean isPermanent_local = false;

        // ----------- Printing Local Variables -----------
        System.out.println("Employee Details (Local Variables):");
        System.out.println("Name: " + employeeName_local);
        System.out.println("ID: " + employeeId_local);
        System.out.println("Salary: " + salary_local);
        System.out.println("Department: " + department_local);
        System.out.println("Designation: " + designation_local);
        System.out.println("Experience: " + experience_local);
        System.out.println("Email: " + email_local);
        System.out.println("Phone: " + phoneNumber_local);
        System.out.println("Company Name: " + companyName_local);
        System.out.println("Location: " + companyLocation_local);
        System.out.println("Company Strength: " + companyStrength_local);
        System.out.println("Bonus: " + bonus_local);
        System.out.println("Project: " + projectName_local);
        System.out.println("Manager: " + managerName_local);
        System.out.println("Permanent Employee: " + isPermanent_local);

        System.out.println();

        // ----------- Printing Static Variables -----------
        System.out.println("Employee Details (Static Variables):");
        System.out.println("Name: " + CompanyDetails.employeeName);
        System.out.println("ID: " + CompanyDetails.employeeId);
        System.out.println("Salary: " + CompanyDetails.salary);
        System.out.println("Department: " + CompanyDetails.department);
        System.out.println("Designation: " + CompanyDetails.designation);
        System.out.println("Experience: " + CompanyDetails.experience);
        System.out.println("Email: " + CompanyDetails.email);
        System.out.println("Phone: " + CompanyDetails.phoneNumber);
        System.out.println("Company Name: " + CompanyDetails.companyName);
        System.out.println("Location: " + CompanyDetails.companyLocation);
        System.out.println("Company Strength: " + CompanyDetails.companyStrength);
        System.out.println("Bonus: " + CompanyDetails.bonus);
        System.out.println("Project: " + CompanyDetails.projectName);
        System.out.println("Manager: " + CompanyDetails.managerName);
        System.out.println("Permanent Employee: " + CompanyDetails.isPermanent);
    }
}
