class Transaction {
    String transactionID;
    double amount;
    CreditCard cardUsed;

    public void getTransactionDetails() {
        System.out.println("ID: " + transactionID);
		System.out.println(" Amount: " + amount);
        cardUsed.getCardDetails();
    }
}
