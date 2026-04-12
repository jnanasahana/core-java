class SuperMarketExecutor{
	
	public static void main(String[] args){
        
        SuperMarket ref = new SuperMarket();
        
        boolean added = ref.addproductNames("Vegtables");
        System.out.println(added);
		
		added = ref.addproductNames("Jucie");
        System.out.println(added);
		
		added = ref.addproductNames("Biscuits");
        System.out.println(added);
		
		added = ref.addproductNames("Milk");
        System.out.println(added);
		
		added = ref.addproductNames("Curd");
        System.out.println(added);
		
		added = ref.addproductNames("Basamathi rice");
        System.out.println(added);
		
		added = ref.addproductNames("rice flour");
        System.out.println(added);
		
		added = ref.addproductNames("Ice cream");
        System.out.println(added);
		
		added = ref.addproductNames("chocolate");
        System.out.println(added);
		
		ref.getSuperMarketDetails();
	}
}