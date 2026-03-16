class Hospital {

    static String doctorNames[] = {"Dr. Ravi", "Dr. Meena", "Dr. Arjun", "Dr. Priya"};

    public static void getDoctorNames() {

        System.out.println("Hospital Doctors:\n");

        for(String doctor : doctorNames) {
            System.out.println(doctor);
        }
    }
}