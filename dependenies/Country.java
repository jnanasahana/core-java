class Country {
    static void run(double initialFunds) {
        System.out.println("Country: National level execution started with $" + initialFunds);
        State.run(initialFunds);
    }
}
