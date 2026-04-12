class MortuaryRunnerTwo {

    public static void main(String[] args) {

        DeadBody d = new DeadBody();
        d.bodyId = 103;
        d.name = "Kiran";

        // Constructor injection
        Mortuary m = new Mortuary(3, "Chennai", "Government", d);

        m.getMortuaryDetails();
    }
}