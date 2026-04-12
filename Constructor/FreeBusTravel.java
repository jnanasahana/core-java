class FreeBusTravel {

    int passId;
    String passengerName;
    String source;
    String destination;
    Aadhaar aadhaar;

    // Default constructor
    FreeBusTravel() {
    }

    // Constructor injection
    FreeBusTravel(int passId, String passengerName, String source, String destination, Aadhaar aadhaar) {
        this.passId = passId;
        this.passengerName = passengerName;
        this.source = source;
        this.destination = destination;
        this.aadhaar = aadhaar;
    }

    public void getTravelDetails() {
        System.out.println("Pass Id: " + passId);
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);

        aadhaar.getAadhaarDetails(); // no if condition
    }

    // Method injection
    public boolean createAadhaar(Aadhaar aadhaar) {
        this.aadhaar = aadhaar;
        return true;
    }
}