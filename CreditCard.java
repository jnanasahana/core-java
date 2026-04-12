class CreditCard {
    String cardNumber;
    String expiryDate;
    double creditLimit;

    public void getCardDetails() {
        System.out.println("Card No: " + cardNumber);
		System.out.println(" Expires: " + expiryDate);
		System.out.println(" Limit: " + creditLimit);
    }
}


