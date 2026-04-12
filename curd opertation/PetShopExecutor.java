class PetShopExecutor {

    public static void main(String[] args){

        PetShop ref = new PetShop();

        boolean added = ref.addaccessories("Dog Food");
        System.out.println(added);

        added = ref.addaccessories("Cat Toy");
        System.out.println(added);

        added = ref.addaccessories("Leash");
        System.out.println(added);

        added = ref.addaccessories("Pet Shampoo");
        System.out.println(added);

        added = ref.addaccessories("Bird Cage");
        System.out.println(added);

        added = ref.addaccessories("Fish Tank");
        System.out.println(added);

        added = ref.addaccessories("Pet Bed");
        System.out.println(added);

        added = ref.addaccessories("Chew Bone");
        System.out.println(added);

        added = ref.addaccessories("Collar");
        System.out.println(added);

        added = ref.addaccessories("Pet Brush");
        System.out.println(added);

        added = ref.addaccessories("Food Bowl");
        System.out.println(added);

        added = ref.addaccessories("Water Bottle");
        System.out.println(added);

        added = ref.addaccessories("Carrier Bag");
        System.out.println(added);

        added = ref.addaccessories("Training Pads");
        System.out.println(added);

        added = ref.addaccessories("Pet Clothes");
        System.out.println(added);

        added = ref.addaccessories("Scratch Post");
        System.out.println(added);

        // Extra (will fail because size = 16)
        added = ref.addaccessories("Extra Item");
        System.out.println(added);

        ref.getPetShopDetails();
    }
}