class Clinic {
    String clinicName;
    String doctorOnDuty;
    Appointment currentAppt;

    public void getClinicDetails() {
        System.out.println("Clinic: " + clinicName); 
		System.out.println(" Doctor Name " + doctorOnDuty);
        currentAppt.getAppointmentDetails();
    }
}