class Paytm {

    static void CreateWallet(String name, String email, String password,
                             long phoneNo, String kycStatus,
                             double balance, String country) {

        System.out.println("Paytm Wallet Created\n");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("PhoneNo: " + phoneNo);
        System.out.println("KYC Status: " + kycStatus);
        System.out.println("Balance: " + balance);
        System.out.println("Country: " + country);
    }
}