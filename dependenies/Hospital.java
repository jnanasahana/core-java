class Hospital{

	static void bookAppointment(String patientName, String symptom){
		System.out.println("Appointment booked in Hospital");
		Nurse.basicCheck(patientName, symptom, true, false);
	}
}