class IceCreamRunner {

    public static void main(String[] args) {

        IceCream ice = new IceCream();
        ice.iceCreamId = 1;
        ice.brand = "Amul";
        ice.type = "Cone";

        Flavour f = new Flavour();
        f.flavourName = "Chocolate";
        f.price = 50;

        // Direct reference
        ice.flavour = f;

        ice.getIceCreamDetails();
    }
}