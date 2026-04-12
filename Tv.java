class Tv {
    public String brand;
    public int screenSize; // in inches
    public String resolution; // e.g., 4K, OLED, QLED
    public double price;
    public boolean isSmartTv;
    public Remote remote; // Association (Has-A)

    public void showTvDetails() {
        System.out.println("--- Television Specifications ---");
        System.out.println("Brand: " + brand);
        System.out.println("Screen Size: " + screenSize + " inches");
        System.out.println("Display: " + resolution);
        System.out.println("Price: ₹" + price);
        System.out.println("Smart Features: " + (isSmartTv ? "Enabled" : "Disabled"));
        if (remote != null) {
            System.out.println("--- Remote Control Pairing ---");
            remote.displayRemoteInfo();
        }
        System.out.println("---------------------------------");
    }
}