class PulseHubRunner {

    public static void main(String[] args){

        PulseHub pulseHub = new PulseHub();

        pulseHub.login("sanu", "12345");
        pulseHub.login(9876543210L);

    }

}