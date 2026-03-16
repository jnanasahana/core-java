class Olympics{
	static String sportNames[] = {"swimming", "shuttle", "hockey"};
	
	public static void getSportName(){
		System.out.println("getSportName invoke\n");
		System.out.println("The Olympics Games are: \n");
		for(String sportName: sportNames){
			System.out.println(sportName);
		}
	System.out.println("end of getSportName invoke\n");
	}
}


