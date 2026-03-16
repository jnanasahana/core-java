class PatientRunner{
	public static void main(String[] args){
		System.out.println("Main started");
		Patient.getsick();
		Doctor.gettreat("Baba", "Fever");
		System.out.println("Main ended");
	}
}