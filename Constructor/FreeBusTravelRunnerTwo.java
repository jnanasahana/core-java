class FreeBusTravelRunnerTwo {

    public static void main(String[] args) {

        Aadhaar ad = new Aadhaar();
        ad.aadhaarNumber = 456789123012L;
        ad.name = "Sita";

        // Using constructor
        FreeBusTravel travel = new FreeBusTravel(
                103, "Sita", "Mandya", "Mysore", ad);

        travel.getTravelDetails();
    }
}