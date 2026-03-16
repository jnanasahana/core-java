class State {
    static void run(double funds) {
        System.out.println("State: State level receiving data: $" + funds);
        District.run(funds);
    }
}
