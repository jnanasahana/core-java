class PostMessage {

    void post(String message){
        System.out.println("Posting Message");
        System.out.println("Message: " + message);
    }

    void post(String message, String username){
        System.out.println("Posting Message with Username");
        System.out.println("Username: " + username);
        System.out.println("Message: " + message);
    }

}