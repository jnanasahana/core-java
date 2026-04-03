class GamingCompany {

    // ----- 15 Static Variables -----
    static String companyName;
    static String founderName;
    static int establishedYear;
    static String headquarters;
    static int totalGamesDeveloped;
    static int totalEmployees;
    static double annualRevenue;
    static String mainGameEngine;
    static boolean multiplayerSupport;
    static String topGame;
    static int totalDownloads;
    static double marketValue;
    static String platformSupport;
    static String companyEmail;
    static boolean esportsDivision;

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String companyName_local = "NextGen Studios";
        String founderName_local = "Arjun Mehta";
        int establishedYear_local = 2012;
        String headquarters_local = "Bangalore";
        int totalGamesDeveloped_local = 35;
        int totalEmployees_local = 500;
        double annualRevenue_local = 120000000;
        String mainGameEngine_local = "Unity";
        boolean multiplayerSupport_local = true;
        String topGame_local = "Battle Arena X";
        int totalDownloads_local = 50000000;
        double marketValue_local = 850000000;
        String platformSupport_local = "PC, Console, Mobile";
        String companyEmail_local = "contact@nextgenstudios.com";
        boolean esportsDivision_local = true;

        System.out.println("Gaming Company Details (Local Variables):");
        System.out.println("Company Name: " + companyName_local);
        System.out.println("Founder: " + founderName_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Headquarters: " + headquarters_local);
        System.out.println("Total Games Developed: " + totalGamesDeveloped_local);
        System.out.println("Total Employees: " + totalEmployees_local);
        System.out.println("Annual Revenue: " + annualRevenue_local);
        System.out.println("Main Game Engine: " + mainGameEngine_local);
        System.out.println("Multiplayer Support: " + multiplayerSupport_local);
        System.out.println("Top Game: " + topGame_local);
        System.out.println("Total Downloads: " + totalDownloads_local);
        System.out.println("Market Value: " + marketValue_local);
        System.out.println("Platform Support: " + platformSupport_local);
        System.out.println("Company Email: " + companyEmail_local);
        System.out.println("Esports Division: " + esportsDivision_local);

        System.out.println();

        System.out.println("Gaming Company Details (Static Variables):");
        System.out.println("Company Name: " + GamingCompany.companyName);
        System.out.println("Founder: " + GamingCompany.founderName);
        System.out.println("Established Year: " + GamingCompany.establishedYear);
        System.out.println("Headquarters: " + GamingCompany.headquarters);
        System.out.println("Total Games Developed: " + GamingCompany.totalGamesDeveloped);
        System.out.println("Total Employees: " + GamingCompany.totalEmployees);
        System.out.println("Annual Revenue: " + GamingCompany.annualRevenue);
        System.out.println("Main Game Engine: " + GamingCompany.mainGameEngine);
        System.out.println("Multiplayer Support: " + GamingCompany.multiplayerSupport);
        System.out.println("Top Game: " + GamingCompany.topGame);
        System.out.println("Total Downloads: " + GamingCompany.totalDownloads);
        System.out.println("Market Value: " + GamingCompany.marketValue);
        System.out.println("Platform Support: " + GamingCompany.platformSupport);
        System.out.println("Company Email: " + GamingCompany.companyEmail);
        System.out.println("Esports Division: " + GamingCompany.esportsDivision);
    }
}
