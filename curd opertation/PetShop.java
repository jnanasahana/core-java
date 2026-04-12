class PetShop {

    String accessories[] = new String[16];
    int index;

    public boolean addaccessories(String accessory) {

        boolean isAdded = false;

        if (index < accessories.length) {

            if (accessory != null && !accessory.isEmpty()) {
                accessories[index++] = accessory;
                isAdded = true;
            } else {
                System.out.println("Accessory is invalid");
            }

        } else {
            System.out.println("PetShop is full...");
        }

        return isAdded;
    }

    public void getPetShopDetails() {
        for (String accessory : accessories) {
            System.out.println(accessory);
        }
    }
}