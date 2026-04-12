class MedicalShop {

    String medicineNames[] = new String[10];
    int index;

    public boolean addmedicineNames(String medicine) {

        boolean isAdded = false;

        if (index < medicineNames.length) {

            if (medicine != null && !medicine.isEmpty()) {
                medicineNames[index++] = medicine;
                isAdded = true;
            } else {
                System.out.println("Medicine is invalid");
            }

        } else {
            System.out.println("MedicalShop is full...");
        }

        return isAdded;
    }

    public void getMedicalShopDetails() {
        for (String medicine : medicineNames) {
            System.out.println(medicine);
        }
    }
}