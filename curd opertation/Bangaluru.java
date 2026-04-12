class Bangaluru{

	int pincodes[] = new int[5];
	int index;
	
	//create operation
	public boolean addpincode (int pincode){

		boolean isPinCodeAdd = false;
		
		if(index < pincodes.length){
			
			if(pincode != 0 && pincode < 0){
				pincodes[index++] = pincode;
				isPinCodeAdd = true;
			
			}else
			System.out.println("Entered pincode is invaild\n");
		}else
			System.out.println("contant us later...");
		
		return isPinCodeAdd;
	}
	
	public void getpincodedetails(){
		System.out.println("Entered Pin Code details:\n");
		for(int pincode : pincodes)
			System.out.println(pincodes);
	}
}