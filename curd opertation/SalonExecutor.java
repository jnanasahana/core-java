class SalonExecutor {

    public static void main(String[] args) {

        Salon ref = new Salon();

        boolean added = ref.addservices("Haircut");
        System.out.println(added);

        added = ref.addservices("Facial");
        System.out.println(added);

        added = ref.addservices("Hair Coloring");
        System.out.println(added);

        added = ref.addservices("Shaving");
        System.out.println(added);

        added = ref.addservices("Manicure");
        System.out.println(added);

        added = ref.addservices("Pedicure");
        System.out.println(added);

        added = ref.addservices("Spa");
        System.out.println(added);

        added = ref.addservices("Massage");
        System.out.println(added);

        ref.getSalonDetails();
    }
}