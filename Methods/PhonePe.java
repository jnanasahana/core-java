class PhonePe{
	static double searchInsurancePremium(String insuranceName){
		System.out.print("searchInsurancePremium invoked...");
		
		if(insuranceName == "Hdfc Ergo"){
			return 85999;
		}
		else if(insuranceName == "Star Health"){
			return 79555;
		}
		else if(insuranceName == "Icic Lombard"){
			return 68999;
		}
		else if(insuranceName == "Aqua"){
			return 75999;
		}
		else if(insuranceName == "Jeevan Saathi"){
			return 55999;
		}
		else{
			System.out.print("Searching Insurance named not found");
		return 0.0;
		}
	}
}