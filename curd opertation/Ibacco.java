class Ibacco{
	
	String iceCreams[] = new String[10];
	int index;
	
	//create operation
	
	public boolean addiceCream(String iceCream){
		boolean isiceCreamAdded = false;
		
		if(index < iceCreams.length){
			
			if(iceCream != null && !iceCream.isEmpty()){
				iceCreams[index++] = iceCream;
				isiceCreamAdded = true;
				}else
				System.out.println("Given iceCream is invaild:");
		}else
		System.out.println("Ibacco is full icecream length contcat us later...");
	return isiceCreamAdded;
	}
	
	public void geticeCream(){
		System.out.println("The available iceCream are:");
		for(String iceCream : iceCreams){
			System.out.println(iceCream);
		}
	}
	
	//getby name
	public String geticeCreamByName(String iceCream){
		String name = null;
		
		for(String ice : iceCreams){
			if(ice == iceCream){
				name = iceCream;
				break;
			}
		}

		if(name == null)
			System.out.println(iceCream+ " Is not found");
		
		return name;
	}
	
	//update operation
	public boolean updateiceCream(String existingiceCream, String updatediceCream){
		boolean isiceCreamisUpdated = false;
		
		for (int index = 0; index < iceCreams.length; index++){
			if(iceCreams[index] == existingiceCream){
				iceCreams[index] = updatediceCream;
				isiceCreamisUpdated = true;
			}
			
			if(isiceCreamisUpdated == false){
				System.out.println(existingiceCream+ "is not updated");
			}
		}
		return isiceCreamisUpdated;
	}
}