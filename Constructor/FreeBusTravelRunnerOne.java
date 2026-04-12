class FreeBusTravelRunnerOne {

    public static void main(String[] args) {

        FreeBusTravel travel = new FreeBusTravel();
        travel.passId = 102;
        travel.passengerName = "Ram";
        travel.source = "Tumkur";
        travel.destination = "Bangalore";

        Aadhaar ad = new Aadhaar();
        ad.aadhaarNumber = 987654321012L;
        ad.name = "Ram";

        // Using method
        travel.createAadhaar(ad);

        travel.getTravelDetails();
    }
}