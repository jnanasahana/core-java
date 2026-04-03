class ShoppingMall {

    static String mallName;
    static String location;
    static int totalShops;
    static int totalFloors;
    static boolean parkingAvailable;
    static int parkingCapacity;
    static String openingTime;
    static String closingTime;
    static String foodCourtName;
    static int totalEmployees;
    static String managerName;
    static double annualRevenue;
    static boolean cinemaAvailable;
    static int securityStaff;
    static String contactNumber;

    public static void main(String[] args) {

        String mallName_local = "Orion Mall";
        String location_local = "Rajajinagar";
        int totalShops_local = 150;
        int totalFloors_local = 5;
        boolean parkingAvailable_local = true;
        int parkingCapacity_local = 500;
        String openingTime_local = "10:00 AM";
        String closingTime_local = "10:00 PM";
        String foodCourtName_local = "Taste Hub";
        int totalEmployees_local = 300;
        String managerName_local = "Mr. Reddy";
        double annualRevenue_local = 50_000_000;
        boolean cinemaAvailable_local = true;
        int securityStaff_local = 40;
        String contactNumber_local = "080-44445555";

        System.out.println("Shopping Mall Details (Local Variables):");
        System.out.println("Mall Name: " + mallName_local);
        System.out.println("Location: " + location_local);
        System.out.println("Total Shops: " + totalShops_local);
        System.out.println("Total Floors: " + totalFloors_local);
        System.out.println("Parking Available: " + parkingAvailable_local);
        System.out.println("Parking Capacity: " + parkingCapacity_local);
        System.out.println("Opening Time: " + openingTime_local);
        System.out.println("Closing Time: " + closingTime_local);
        System.out.println("Food Court: " + foodCourtName_local);
        System.out.println("Employees: " + totalEmployees_local);
        System.out.println("Manager: " + managerName_local);
        System.out.println("Annual Revenue: " + annualRevenue_local);
        System.out.println("Cinema Available: " + cinemaAvailable_local);
        System.out.println("Security Staff: " + securityStaff_local);
        System.out.println("Contact: " + contactNumber_local);

        System.out.println();
        System.out.println("Shopping Mall Details (Static Variables):");
        System.out.println("Mall Name: " + ShoppingMall.mallName);
        System.out.println("Location: " + ShoppingMall.location);
        System.out.println("Total Shops: " + ShoppingMall.totalShops);
        System.out.println("Total Floors: " + ShoppingMall.totalFloors);
        System.out.println("Parking Available: " + ShoppingMall.parkingAvailable);
        System.out.println("Parking Capacity: " + ShoppingMall.parkingCapacity);
        System.out.println("Opening Time: " + ShoppingMall.openingTime);
        System.out.println("Closing Time: " + ShoppingMall.closingTime);
        System.out.println("Food Court: " + ShoppingMall.foodCourtName);
        System.out.println("Employees: " + ShoppingMall.totalEmployees);
        System.out.println("Manager: " + ShoppingMall.managerName);
        System.out.println("Annual Revenue: " + ShoppingMall.annualRevenue);
        System.out.println("Cinema Available: " + ShoppingMall.cinemaAvailable);
        System.out.println("Security Staff: " + ShoppingMall.securityStaff);
        System.out.println("Contact: " + ShoppingMall.contactNumber);
    }
}
