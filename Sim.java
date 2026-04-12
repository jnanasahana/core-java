class Sim {
    public String networkProvider; // e.g., Jio, Airtel, VI
    public String simType;        // e.g., Nano, Micro, eSIM
    public String phoneNumber;
    public boolean is5GSupported;
    public double talktimeBalance;

    public void displaySimInfo() {
        System.out.println("Network: " + networkProvider);
        System.out.println("Type: " + simType);
        System.out.println("Number: " + phoneNumber);
        System.out.println("5G Ready: " + is5GSupported);
        System.out.println("Balance: ₹" + talktimeBalance);
    }
}