class SBIAccExecutor {

    public static void main(String[] args) {

        SBIAcc.credit(5250);
        double balanceavilable = SBIAcc.getBalance();
        System.out.println("The balance amount: " + balanceavilable);
		
		SBIAcc.debit(1000);
		double balance = SBIAcc.getBalance();
		System.out.println("The balance after debit amount:"+ balance);
    }
}