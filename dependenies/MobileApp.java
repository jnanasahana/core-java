class MobileApp{

	static void register(String name, String symptom, String email, long phone){
		System.out.println("Patient registered in Mobile App");
		Reception.book(name, symptom, email, phone);
	}
}