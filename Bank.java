public class Bank {
    public String bankName;
    public String branch;
    public String ifscCode;
    public double interestRate; 
    public AccountHolder accountHolder; 

    public void getBankDetails() {
        System.out.println("--- Bank Account Details ---");
        System.out.println("Bank: " + bankName);
        System.out.println("Branch: " + branch);
        System.out.println("IFSC: " + ifscCode);
        System.out.println("Interest Rate: " + interestRate + "%");
        if (accountHolder != null) {
            accountHolder.getHolderDetails();
        }
        System.out.println("----------------------------");
    }
}