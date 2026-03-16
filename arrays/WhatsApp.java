class WhatsApp {

    static void CreateAccount(String name, long phoneNo, String status,
                              String email, String country,
                              String profilePhoto, boolean isBusiness) {

        System.out.println("WhatsApp Account Created\n");
        System.out.println("Name: " + name);
        System.out.println("PhoneNo: " + phoneNo);
        System.out.println("Status: " + status);
        System.out.println("Email: " + email);
        System.out.println("Country: " + country);
        System.out.println("Profile Photo: " + profilePhoto);
        System.out.println("Business Account: " + isBusiness);
    }
}