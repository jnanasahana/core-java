class TrafficSignalExecutorTwo {

    public static void main(String[] any) {

        Cop c = new Cop();
        c.copId = 1;
        c.copName = "Jon";

        TrafficSignal t = new TrafficSignal(1, "Bangalore", "traffic", c);

        t.getSignalDetails();
    }
}