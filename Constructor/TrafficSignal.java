class TrafficSignal {

    int signalId;
    String signalLocation;
    String signalType;
    Cop cop;

    TrafficSignal() {
    }

    TrafficSignal(int signalId, String signalLocation, String signalType, Cop cop) {
        this.signalId = signalId;
        this.signalLocation = signalLocation;
        this.signalType = signalType;
        this.cop = cop;
    }

    public void getSignalDetails() {
        System.out.println("The Signal Id is: " + signalId);
        System.out.println("The Signal Location is: " + signalLocation);
        System.out.println("The Signal Type is: " + signalType);

	}

    public boolean createCop(Cop cop) {
        this.cop = cop;
        return true;
    }
}