class DigitalZone {

    String[] laptopBrandNames = new String[6];
    int index;

    public boolean addlaptopBrandNames(String brand) {

        boolean isAdded = false;

        if (index < laptopBrandNames.length) {

            if (brand != null && !brand.isEmpty()) {
                laptopBrandNames[index++] = brand;
                isAdded = true;
            } else {
                System.out.println("Brand is invalid");
            }

        } else {
            System.out.println("DigitalZone is full...");
        }

        return isAdded;
    }

    public void getDigitalZoneDetails() {
        for (String brand : laptopBrandNames) {
            System.out.println(brand);
        }
    }
}