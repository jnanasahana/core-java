class IceCreamRunnerOne {

    public static void main(String[] args) {

        IceCream ice = new IceCream();
        ice.iceCreamId = 2;
        ice.brand = "Kwality Walls";
        ice.type = "Cup";

        Flavour f = new Flavour();
        f.flavourName = "Vanilla";
        f.price = 40;

        // Using method
        ice.createFlavour(f);

        ice.getIceCreamDetails();
    }
}