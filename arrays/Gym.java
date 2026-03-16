class Gym{
	static String equipments[] = {"Treadmill", "Dumbbells", "Bench Press", "Squat Rack", "Cycling Machine"};
	
	public static void getEquipments(){
		System.out.println("Gym Equipments:\n");
		
		for(String equipment: equipments){
			System.out.println(equipment);
		}
	}
}