class Clinic {
    int clinicId;
    String clinicNames;
    String clinicType;
    String clinicLocation;
    Doctor doctor;

    public void getClinicDetails() {
        System.out.println("Clinic Info.....:");
        System.out.println("The clinicId is: " + clinicId);
        System.out.println("The clinicNames is: " + clinicNames);
        System.out.println("The clinicType is: " + clinicType);
        System.out.println("The clinicLocation is: " + clinicLocation);

        doctor.getDoctorDetails();
    }
}