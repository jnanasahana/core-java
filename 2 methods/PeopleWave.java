class PeopleWave {

    void login(String username, String password){
        System.out.println("PeopleWave Login using Username and Password");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    void login(long mobile){
        System.out.println("PeopleWave Login using Mobile Number");
        System.out.println("Mobile: " + mobile);
    }
}