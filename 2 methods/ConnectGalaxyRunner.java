class ConnectGalaxyRunner {

    public static void main(String[] args){

        ConnectGalaxy connectGalaxy = new ConnectGalaxy();

        connectGalaxy.login("Jnana", "mypassword123");
        connectGalaxy.login(9876543210L);

    }

}