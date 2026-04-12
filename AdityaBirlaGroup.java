class AdityaBirlaGroup {
    public String chairman;
    public String headquarters;
    public String partnershipType; // e.g., Title Sponsor, Kit Partner
    public double sponsorshipAmount; // In Crores
    public RCB rcbTeam; // Association (Has-A)

    public void showPartnershipDetails() {
        System.out.println("--- Aditya Birla Group Sponsorship ---");
        System.out.println("Chairman: " + chairman);
        System.out.println("HQ: " + headquarters);
        System.out.println("Partnership: " + partnershipType);
        System.out.println("Value: ₹" + sponsorshipAmount + " Cr");
        if (rcbTeam != null) {
            System.out.println("--- Partner Team: RCB ---");
            rcbTeam.displayTeamInfo();
        }
        System.out.println("---------------------------------------");
    }
}