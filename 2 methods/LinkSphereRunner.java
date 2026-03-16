class LinkSphereRunner {

    public static void main(String[] args){

        LinkSphere linkSphere = new LinkSphere();

        linkSphere.login("Jnana", "mypassword123");
        linkSphere.login(9876543210L);

    }
}