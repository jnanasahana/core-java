class SBIAcc{
	
	static double balance;
	
	static double getBalance(){
		return balance;
	}
	
	static void credit(double amount){
		if(amount>0.0){
			balance = balance + amount;
	}else{
		System.out.println("Invalid");
	}
	}
	
	static void debit(double amount){
		balance = balance - amount;
	}
}