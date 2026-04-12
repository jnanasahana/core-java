class RealEstate {
    public String agencyName;
    public String agentName;
    public String licenseNumber;
    public double commissionRate;
    public Property property; // Association (Has-A)

    public void showAgencyDetails() {
        System.out.println("--- Real Estate Agency Details ---");
        System.out.println("Agency: " + agencyName);
        System.out.println("Agent: " + agentName);
        System.out.println("License: " + licenseNumber);
        System.out.println("Commission: " + commissionRate + "%");
        if (property != null) {
            System.out.println("--- Listing Details ---");
            property.displayPropertyInfo();
        }
        System.out.println("----------------------------------");
    }
}