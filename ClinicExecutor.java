class ClinicExecutor {
    public static void main(String[] args) {
        Clinic c = new Clinic();
        Appointment a = new Appointment();
        a.patientName = "John Smith";
		a.timeSlot = "10:30 AM"; 
		a.isEmergency = false;
        c.clinicName = "City Health";
		c.doctorOnDuty = "Dr. Adams"; 
		c.currentAppt = a;
        c.getClinicDetails();
    }
}