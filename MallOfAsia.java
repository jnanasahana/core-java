class MallOfAsia {
    public String location; // e.g., Hebbal
    public int totalFloors;
    public int numberOfShops;
    public boolean hasMultiplex;
    public double parkingCapacity;

    public void displayMallInfo() {
        System.out.println("Mall Location: " + location);
        System.out.println("Floors: " + totalFloors);
        System.out.println("Shops: " + numberOfShops);
        System.out.println("Multiplex: " + (hasMultiplex ? "Yes (PVR/Inox)" : "No"));
        System.out.println("Parking for: " + parkingCapacity + " vehicles");
    }
}