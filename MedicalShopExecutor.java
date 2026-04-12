class MedicalShopExecutor {

    public static void main(String[] args) {

        MedicalShop ref = new MedicalShop();

        boolean added = ref.addmedicineNames("Paracetamol");
        System.out.println(added);

        added = ref.addmedicineNames("Dolo 650");
        System.out.println(added);

        added = ref.addmedicineNames("Crocin");
        System.out.println(added);

        added = ref.addmedicineNames("Aspirin");
        System.out.println(added);

        added = ref.addmedicineNames("Amoxicillin");
        System.out.println(added);

        added = ref.addmedicineNames("Ibuprofen");
        System.out.println(added);

        added = ref.addmedicineNames("Cetirizine");
        System.out.println(added);

        added = ref.addmedicineNames("Metformin");
        System.out.println(added);

        added = ref.addmedicineNames("Omeprazole");
        System.out.println(added);

        added = ref.addmedicineNames("Azithromycin");
        System.out.println(added);

        added = ref.addmedicineNames("Vitamin C");
        System.out.println(added);

        ref.getMedicalShopDetails();
    }
}