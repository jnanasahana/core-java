class BangaluruExecutor{
	
	public static void main(String[] args){
		
		Bangaluru ref = new Bangaluru();
		
		boolean added = ref.addpincode(577101);
		System.out.println("added");
		
		added = ref.addpincode(577102);
		System.out.println("added");
		
		added = ref.addpincode(577103);
		System.out.println("added");
		
		added = ref.addpincode(577104);
		System.out.println("added");
		
		added = ref.addpincode(577105);
		System.out.println("added");
		
		added = ref.addpincode(577156);
		System.out.println("added");
		
		ref.getpincodedetails();
	}
}