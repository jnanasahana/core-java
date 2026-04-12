class Bangalore {
    public String areaName;
    public int pinCode;
    public String famousFor; // e.g., IT Hub, Garden City
    public double averageTrafficIndex;
    public MallOfAsia mallOfAsia; // Association (Has-A)

    public void showCityDetails() {
        System.out.println("--- City Information (Bengaluru) ---");
        System.out.println("Area: " + areaName);
        System.out.println("PIN: " + pinCode);
        System.out.println("Famous For: " + famousFor);
        System.out.println("Traffic Index: " + averageTrafficIndex);
        if (mallOfAsia != null) {
            System.out.println("--- Landmark Details ---");
            mallOfAsia.displayMallInfo();
        }
        System.out.println("------------------------------------");
    }
}