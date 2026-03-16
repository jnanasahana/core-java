class TalkSphereRunner {

    public static void main(String[] args) {

        TalkSphere talk = new TalkSphere();
        talk.login("sanu", "12345");
        talk.login(9876543210L);

    }

}