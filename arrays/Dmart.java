class Dmart{
	static String groceryItem[] = {"Rice", "Oil", "Sugar", "Milk", "Wheat", "Flour"};
	
	public static void getGoceryItems(){
		System.out.println("Dmart Grocery Items:\n");
		
		for(String item: groceryItem){
			System.out.println(item);
		}
	}
}