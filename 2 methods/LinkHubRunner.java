class LinkHubRunner {

    public static void main(String[] args){

        LinkHub linkHub = new LinkHub();

        linkHub.login("sanu", "12345");
        linkHub.login(9876543210L);

    }

}