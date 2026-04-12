class Mobile {
    public String brand;
    public String model;
    public int ramGB;
    public int storageGB;
    public double price;
    public Sim sim; // Association (Has-A)

    public void showMobileSpecs() {
        System.out.println("--- Mobile Specifications ---");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("RAM/ROM: " + ramGB + "GB / " + storageGB + "GB");
        System.out.println("Price: ₹" + price);
        if (sim != null) {
            System.out.println("--- SIM Card Details ---");
            sim.displaySimInfo();
        } else {
            System.out.println("No SIM card detected.");
        }
        System.out.println("-----------------------------");
    }
}