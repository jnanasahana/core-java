class Swiggy {

    static void CreateAccount(String name, String email, String password,
                              long phoneNo, String membership,
                              int totalOrders, String city) {

        System.out.println("Swiggy Account Created\n");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("PhoneNo: " + phoneNo);
        System.out.println("Membership: " + membership);
        System.out.println("Total Orders: " + totalOrders);
        System.out.println("City: " + city);
    }
}