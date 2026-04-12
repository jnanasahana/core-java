class Property {
    public String propertyType; // e.g., Apartment, Villa, Plot
    public String location;
    public double areaSqFt;
    public double price;
    public boolean isReadyToMove;

    public void displayPropertyInfo() {
        System.out.println("Type: " + propertyType);
        System.out.println("Location: " + location);
        System.out.println("Area: " + areaSqFt + " sq.ft");
        System.out.println("Price: ₹" + price);
        System.out.println("Ready to Move: " + isReadyToMove);
    }
}