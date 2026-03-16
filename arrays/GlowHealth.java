class GlowHealth{
	static String productName[] = {"L'Oreal", "Maybelline", "Lakme", "Olay", "Plam", "Cetaphil", "Sugar", "Quench"};
	public static void getProductName(){
		System.out.println("getproductName strats: \n");
		for(String productName: productName){
			System.out.println(productName);
		}
		System.out.println("getproductName ends:\n");
	}
}