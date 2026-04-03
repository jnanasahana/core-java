class BankingSystem {

    // ----- 15 Static Variables -----
    static String bankName;
    static String branchName;
    static String accountHolder;
    static long accountNumber;
    static String accountType;
    static double balance;
    static double interestRate;
    static String ifscCode;
    static String bankLocation;
    static String managerName;
    static int establishedYear;
    static String contactNumber;
    static boolean loanFacility;
    static double minimumBalance;
    static String currencyType;

    public static void main(String[] args) {

        // ----- 15 Local Variables -----
        String bankName_local = "State Bank of India";
        String branchName_local = "MG Road Branch";
        String accountHolder_local = "Rahul";
        long accountNumber_local = 123456789012L;
        String accountType_local = "Savings";
        double balance_local = 50000.0;
        double interestRate_local = 4.5;
        String ifscCode_local = "SBIN0001234";
        String bankLocation_local = "Bangalore";
        String managerName_local = "Mr. Sharma";
        int establishedYear_local = 1955;
        String contactNumber_local = "080-22223333";
        boolean loanFacility_local = true;
        double minimumBalance_local = 1000.0;
        String currencyType_local = "INR";

        System.out.println("Banking Details (Local Variables):");
        System.out.println("Bank Name: " + bankName_local);
        System.out.println("Branch: " + branchName_local);
        System.out.println("Account Holder: " + accountHolder_local);
        System.out.println("Account Number: " + accountNumber_local);
        System.out.println("Account Type: " + accountType_local);
        System.out.println("Balance: " + balance_local);
        System.out.println("Interest Rate: " + interestRate_local);
        System.out.println("IFSC: " + ifscCode_local);
        System.out.println("Location: " + bankLocation_local);
        System.out.println("Manager: " + managerName_local);
        System.out.println("Established Year: " + establishedYear_local);
        System.out.println("Contact: " + contactNumber_local);
        System.out.println("Loan Facility: " + loanFacility_local);
        System.out.println("Minimum Balance: " + minimumBalance_local);
        System.out.println("Currency: " + currencyType_local);

        System.out.println();

        System.out.println("Banking Details (Static Variables):");
        System.out.println("Bank Name: " + BankingSystem.bankName);
        System.out.println("Branch: " + BankingSystem.branchName);
        System.out.println("Account Holder: " + BankingSystem.accountHolder);
        System.out.println("Account Number: " + BankingSystem.accountNumber);
        System.out.println("Account Type: " + BankingSystem.accountType);
        System.out.println("Balance: " + BankingSystem.balance);
        System.out.println("Interest Rate: " + BankingSystem.interestRate);
        System.out.println("IFSC: " + BankingSystem.ifscCode);
        System.out.println("Location: " + BankingSystem.bankLocation);
        System.out.println("Manager: " + BankingSystem.managerName);
        System.out.println("Established Year: " + BankingSystem.establishedYear);
        System.out.println("Contact: " + BankingSystem.contactNumber);
        System.out.println("Loan Facility: " + BankingSystem.loanFacility);
        System.out.println("Minimum Balance: " + BankingSystem.minimumBalance);
        System.out.println("Currency: " + BankingSystem.currencyType);
    }
}
