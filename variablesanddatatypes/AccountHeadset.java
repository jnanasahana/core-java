class AccountHeadset
{
    // -------- Static Variables --------
    static String accountHolder = "Prajwal";
    static int accountNumber = 123456;
    static String bankName = "SBI";
    static String branchName = "Mysore";
    static double balance = 50000.0;
    static String accountType = "Savings";
    static long phoneNumber = 9876543210L;
    static String email = "prajwal@gmail.com";
    static String address = "Bangalore";
    static String IFSC = "SBIN0001234";
    static double headsetPrice = 90.0;
    static String headsetBrand = "Boat";
    static String headsetColor = "Black";
    static boolean isWireless = true;
    static int warrantyYears = 2;

    public static void main(String[] args)
    {
        // -------- Local Variables --------
        String accountHolder_local = "Prajwal";
        int accountNumber_local = 123456;
        String bankName_local = "SBI";
        String branchName_local = "Mysore";
        double balance_local = 50000.0;
        String accountType_local = "Savings";
        long phoneNumber_local = 9876543210L;
        String email_local = "prajwal@gmail.com";
        String address_local = "Bangalore";
        String IFSC_local = "SBIN0001234";
        double headsetPrice_local = 90.0;
        String headsetBrand_local = "Boat";
        String headsetColor_local = "Black";
        boolean isWireless_local = true;
        int warrantyYears_local = 2;

        // -------- Printing Local Variables --------
        System.out.println("----- Local Variables -----");
        System.out.println("Account Holder: " + accountHolder_local);
        System.out.println("Account Number: " + accountNumber_local);
        System.out.println("Bank Name: " + bankName_local);
        System.out.println("Branch Name: " + branchName_local);
        System.out.println("Balance: " + balance_local);
        System.out.println("Account Type: " + accountType_local);
        System.out.println("Phone Number: " + phoneNumber_local);
        System.out.println("Email: " + email_local);
        System.out.println("Address: " + address_local);
        System.out.println("IFSC: " + IFSC_local);
        System.out.println("Headset Price: " + headsetPrice_local);
        System.out.println("Headset Brand: " + headsetBrand_local);
        System.out.println("Headset Color: " + headsetColor_local);
        System.out.println("Is Wireless: " + isWireless_local);
        System.out.println("Warranty Years: " + warrantyYears_local);

        System.out.println();

        // -------- Printing Static Variables --------
        System.out.println("----- Static Variables -----");
        System.out.println("Account Holder: " + AccountHeadset.accountHolder);
        System.out.println("Account Number: " + AccountHeadset.accountNumber);
        System.out.println("Bank Name: " + AccountHeadset.bankName);
        System.out.println("Branch Name: " + AccountHeadset.branchName);
        System.out.println("Balance: " + AccountHeadset.balance);
        System.out.println("Account Type: " + AccountHeadset.accountType);
        System.out.println("Phone Number: " + AccountHeadset.phoneNumber);
        System.out.println("Email: " + AccountHeadset.email);
        System.out.println("Address: " + AccountHeadset.address);
        System.out.println("IFSC: " + AccountHeadset.IFSC);
        System.out.println("Headset Price: " + AccountHeadset.headsetPrice);
        System.out.println("Headset Brand: " + AccountHeadset.headsetBrand);
        System.out.println("Headset Color: " + AccountHeadset.headsetColor);
        System.out.println("Is Wireless: " + AccountHeadset.isWireless);
        System.out.println("Warranty Years: " + AccountHeadset.warrantyYears);
    }
}
