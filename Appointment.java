class Appointment {
    String patientName;
    String timeSlot;
    boolean isEmergency;

    public void getAppointmentDetails() {
        System.out.println("Patient: " + patientName);
		System.out.println(" at " + timeSlot );
        System.out.println("Emergency: " + isEmergency);
    }
}



 