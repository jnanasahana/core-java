class ChatLoop {

    void login(String username, String password){
        System.out.println("ChatLoop Login using Username and Password");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    void login(long mobile){
        System.out.println("ChatLoop Login using Mobile Number");
        System.out.println("Mobile: " + mobile);
    }
}