class FreeBusTravelRunner {

    public static void main(String[] args) {

        FreeBusTravel travel = new FreeBusTravel();
        travel.passId = 101;
        travel.passengerName = "Jnana";
        travel.source = "Bangalore";
        travel.destination = "Mysore";

        Aadhaar ad = new Aadhaar();
        ad.aadhaarNumber = 123456789012L;
        ad.name = "Jnana";

        // Direct object reference
        travel.aadhaar = ad;

        travel.getTravelDetails();
    }
}