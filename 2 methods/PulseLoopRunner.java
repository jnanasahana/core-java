class PulseLoopRunner {

    public static void main(String[] args){

        PulseLoop pulseLoop = new PulseLoop();

        pulseLoop.login("sanu", "12345");
        pulseLoop.login(9876543210L);

    }

}