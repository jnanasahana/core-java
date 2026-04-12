class FinanceExecutor {
    public static void main(String[] args) {
        Transaction tx = new Transaction();
        CreditCard cc = new CreditCard();
        cc.cardNumber = "4111-XXXX-XXXX-1111"; 
		cc.expiryDate = "12/28"; 
		cc.creditLimit = 5000.0;
        tx.transactionID = "TXN-001"; 
		tx.amount = 450.75;
		tx.cardUsed = cc;
        tx.getTransactionDetails();
    }
}