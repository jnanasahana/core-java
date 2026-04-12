class IbaccoExecutor{
	
	public static void main(String[] args){
		
		Ibacco ref = new Ibacco();
		
		boolean added = ref.addiceCream("Vanilla");
		System.out.println(added);
		
		added = ref.addiceCream("rich Vanilla");
		System.out.println(added);
		
		added = ref.addiceCream("Chocolate");
		System.out.println(added);
		
		added = ref.addiceCream("Strawberry");
		System.out.println(added);
		
		added = ref.addiceCream("Butter Pecan");
		System.out.println(added);
		
		added = ref.addiceCream("Cookie Dough");
		System.out.println(added);
		
		added = ref.addiceCream("Cookies and Cream");
		System.out.println(added);
		
		added = ref.addiceCream("Mint Chocolate Chip");
		System.out.println(added);
		
		added = ref.addiceCream("Rocky Road");
		System.out.println(added);
		
		added = ref.addiceCream("Peanut Butter");
		System.out.println(added);
		
		added = ref.addiceCream("Caramel");
		System.out.println(added);
		
		ref.geticeCream();
		
		String iceCream = ref.geticeCreamByName("Vanilla");
		System.out.println(iceCream+ "is available");
		
		boolean updated = ref.updateiceCream("rich Vanilla", "black current");
		System.out.println(updated);
		
		ref.geticeCream();
		
	}
}