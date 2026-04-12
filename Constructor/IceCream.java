class IceCream {

    int iceCreamId;
    String brand;
    String type;
    Flavour flavour;

    // Default constructor
    IceCream() {
    }

    // Parameterized constructor
    IceCream(int iceCreamId, String brand, String type, Flavour flavour) {
        this.iceCreamId = iceCreamId;
        this.brand = brand;
        this.type = type;
        this.flavour = flavour;
    }

    public void getIceCreamDetails() {
        System.out.println("IceCream Id: " + iceCreamId);
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);

        flavour.getFlavourDetails(); // no if condition
    }

    public boolean createFlavour(Flavour flavour) {
        this.flavour = flavour;
        return true;
    }
}