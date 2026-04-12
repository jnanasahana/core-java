class OlympicExecutor{
	
	public static void main(String[] args){
		
		Olympic ref = new Olympic();
		
		boolean added = ref.addSport("Archery");
		System.out.println(added);
		
		added = ref.addSport("Athletics");
		System.out.println(added);
		
		added = ref.addSport("Basketball");
		System.out.println(added);
		
		added = ref.addSport("Badminton");
		System.out.println(added);
		
		added = ref.addSport("Diving");
		System.out.println(added);
		
		added = ref.addSport("Football");
		System.out.println(added);
		
		added = ref.addSport("Golf");
		System.out.println(added);
		
		added = ref.addSport("Handball");
		System.out.println(added);
		
		added = ref.addSport("Volleyball");
		System.out.println(added);
		
		added = ref.addSport("Tennis");
		System.out.println(added);
		
		added = ref.addSport("Table Tennis");
		System.out.println(added);
		
		ref.getSports();
		
	}
}