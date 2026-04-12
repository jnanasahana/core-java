class MortuaryRunner {

    public static void main(String[] args) {

        Mortuary m = new Mortuary();
        m.mortuaryId = 1;
        m.location = "Bangalore";
        m.type = "Government";

        DeadBody d = new DeadBody();
        d.bodyId = 101;
        d.name = "Unknown";

        // Object reference
        m.deadBody = d;

        m.getMortuaryDetails();
    }
}