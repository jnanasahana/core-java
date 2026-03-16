class Uber {

    static void CreateAccount(String name, String email, String password,
                              long phoneNo, String vehicleType,
                              int tripsCompleted, String city) {

        System.out.println("Uber Account Created\n");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("PhoneNo: " + phoneNo);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Trips Completed: " + tripsCompleted);
        System.out.println("City: " + city);
    }
}