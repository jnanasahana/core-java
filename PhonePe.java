class PhonePe {
    public String userName;
    public long phoneNumber;
    public String bankAccountLinked;
    public double walletBalance;
    public History history; // Custom reference (Has-A)

    public void showAppDetails() {
        System.out.println("--- PhonePe User Profile ---");
        System.out.println("User: " + userName);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Bank: " + bankAccountLinked);
        System.out.println("Wallet: ₹" + walletBalance);
        if (history != null) {
            System.out.println("--- Latest Transaction ---");
            history.showTransaction();
        }
        System.out.println("----------------------------");
    }
}