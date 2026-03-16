class Reception{

	static void book(String name, String symptom, String email, long phone){
		System.out.println("Reception booked appointment");
		Hospital.bookAppointment(name, symptom);
	}
}