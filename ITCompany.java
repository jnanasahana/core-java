class ITCompany {

    // ----- 15 Static Variables -----
    static String companyName;
    static String location;
    static int totalEmployees;
    static int totalProjects;
    static String ceoName;
    static double annualRevenue;
    static boolean globalPresence;
    static int foundedYear;
    static String mainTechnology;
    static int hrCount;
    static int developerCount;
    static String contactEmail;
    static String phoneNumber;
    static boolean workFromHome;
    static double averageSalary;

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String companyName_local = "Infosys";
        String location_local = "Bangalore";
        int totalEmployees_local = 300000;
        int totalProjects_local = 1200;
        String ceoName_local = "Salil Parekh";
        double annualRevenue_local = 1500000000;
        boolean globalPresence_local = true;
        int foundedYear_local = 1981;
        String mainTechnology_local = "Cloud Computing";
        int hrCount_local = 5000;
        int developerCount_local = 200000;
        String contactEmail_local = "info@infosys.com";
        String phoneNumber_local = "080-12345678";
        boolean workFromHome_local = true;
        double averageSalary_local = 600000;

        System.out.println("IT Company Details (Local Variables):");
        System.out.println("Company: " + companyName_local);
        System.out.println("Location: " + location_local);
        System.out.println("Employees: " + totalEmployees_local);
        System.out.println("Projects: " + totalProjects_local);
        System.out.println("CEO: " + ceoName_local);
        System.out.println("Revenue: " + annualRevenue_local);
        System.out.println("Global Presence: " + globalPresence_local);
        System.out.println("Founded Year: " + foundedYear_local);
        System.out.println("Technology: " + mainTechnology_local);
        System.out.println("HR Count: " + hrCount_local);
        System.out.println("Developers: " + developerCount_local);
        System.out.println("Email: " + contactEmail_local);
        System.out.println("Phone: " + phoneNumber_local);
        System.out.println("Work From Home: " + workFromHome_local);
        System.out.println("Average Salary: " + averageSalary_local);

        System.out.println();
        System.out.println("IT Company Details (Static Variables):");
        System.out.println("Company: " + ITCompany.companyName);
        System.out.println("Location: " + ITCompany.location);
        System.out.println("Employees: " + ITCompany.totalEmployees);
        System.out.println("Projects: " + ITCompany.totalProjects);
        System.out.println("CEO: " + ITCompany.ceoName);
        System.out.println("Revenue: " + ITCompany.annualRevenue);
        System.out.println("Global Presence: " + ITCompany.globalPresence);
        System.out.println("Founded Year: " + ITCompany.foundedYear);
        System.out.println("Technology: " + ITCompany.mainTechnology);
        System.out.println("HR Count: " + ITCompany.hrCount);
        System.out.println("Developers: " + ITCompany.developerCount);
        System.out.println("Email: " + ITCompany.contactEmail);
        System.out.println("Phone: " + ITCompany.phoneNumber);
        System.out.println("Work From Home: " + ITCompany.workFromHome);
        System.out.println("Average Salary: " + ITCompany.averageSalary);
    }
}
