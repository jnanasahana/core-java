class RCB {
    public String captain;
    public int homeGroundCapacity;
    public String jerseyColor;
    public int trophieCount; // 0 (we hope for one soon!)
    public String coach;

    public void displayTeamInfo() {
        System.out.println("Captain: " + captain);
        System.out.println("Home Ground Capacity: " + homeGroundCapacity);
        System.out.println("Jersey Color: " + jerseyColor);
        System.out.println("Trophies: " + trophieCount);
        System.out.println("Head Coach: " + coach);
    }
}