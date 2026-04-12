class IceCreamRunnerTwo {

    public static void main(String[] args) {

        Flavour f = new Flavour();
        f.flavourName = "Strawberry";
        f.price = 60;

        // Using constructor
        IceCream ice = new IceCream(3, "Arun", "Stick", f);

        ice.getIceCreamDetails();
    }
}