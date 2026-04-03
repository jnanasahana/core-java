class ConstructionCompany {

    // ----- 15 Static Variables -----
    static String companyName;
    static String founderName;
    static int establishedYear;
    static String headquarters;
    static int totalProjectsCompleted;
    static int ongoingProjects;
    static int totalEmployees;
    static double annualRevenue;
    static String specialization;
    static boolean governmentContracts;
    static String topProject;
    static int totalEngineers;
    static double companyRating;
    static String contactEmail;
    static String licenseNumber;

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String companyName_local = "SkyHigh Constructions";
        String founderName_local = "Vikram Reddy";
        int establishedYear_local = 2005;
        String headquarters_local = "Hyderabad";
        int totalProjectsCompleted_local = 120;
        int ongoingProjects_local = 15;
        int totalEmployees_local = 1000;
        double annualRevenue_local = 450000000;
        String specialization_local = "Commercial Buildings";
        boolean governmentContracts_local = true;
        String topProject_local = "Metro City Mall";
        int totalEngineers_local = 200;
        double companyRating_local = 4.5;
        String contactEmail_local = "info@skyhighconstructions.com";
        String licenseNumber_local = "LIC-2020-5678";

        System.out.println("Construction Company Details (Local Variables):");
        System.out.println("Company Name: " + companyName_local);
        System.out.println("Founder: " + founderName_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Headquarters: " + headquarters_local);
        System.out.println("Total Projects Completed: " + totalProjectsCompleted_local);
        System.out.println("Ongoing Projects: " + ongoingProjects_local);
        System.out.println("Total Employees: " + totalEmployees_local);
        System.out.println("Annual Revenue: " + annualRevenue_local);
        System.out.println("Specialization: " + specialization_local);
        System.out.println("Government Contracts: " + governmentContracts_local);
        System.out.println("Top Project: " + topProject_local);
        System.out.println("Total Engineers: " + totalEngineers_local);
        System.out.println("Company Rating: " + companyRating_local);
        System.out.println("Contact Email: " + contactEmail_local);
        System.out.println("License Number: " + licenseNumber_local);

        System.out.println();

        System.out.println("Construction Company Details (Static Variables):");
        System.out.println("Company Name: " + ConstructionCompany.companyName);
        System.out.println("Founder: " + ConstructionCompany.founderName);
        System.out.println("Established Year: " + ConstructionCompany.establishedYear);
        System.out.println("Headquarters: " + ConstructionCompany.headquarters);
        System.out.println("Total Projects Completed: " + ConstructionCompany.totalProjectsCompleted);
        System.out.println("Ongoing Projects: " + ConstructionCompany.ongoingProjects);
        System.out.println("Total Employees: " + ConstructionCompany.totalEmployees);
        System.out.println("Annual Revenue: " + ConstructionCompany.annualRevenue);
        System.out.println("Specialization: " + ConstructionCompany.specialization);
        System.out.println("Government Contracts: " + ConstructionCompany.governmentContracts);
        System.out.println("Top Project: " + ConstructionCompany.topProject);
        System.out.println("Total Engineers: " + ConstructionCompany.totalEngineers);
        System.out.println("Company Rating: " + ConstructionCompany.companyRating);
        System.out.println("Contact Email: " + ConstructionCompany.contactEmail);
        System.out.println("License Number: " + ConstructionCompany.licenseNumber);
    }
}
