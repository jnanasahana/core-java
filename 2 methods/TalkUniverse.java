class TalkUniverse{
	void login(String username, String password){
        System.out.println("TalkUniverse Login using Username and Password");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    void login(long mobile){
        System.out.println("TalkUniverse Login using Mobile Number");
        System.out.println("Mobile: " + mobile);
    }
}