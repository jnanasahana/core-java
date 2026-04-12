class MortuaryRunnerOne {

    public static void main(String[] args) {

        Mortuary m = new Mortuary();
        m.mortuaryId = 2;
        m.location = "Mysore";
        m.type = "Private";

        DeadBody d = new DeadBody();
        d.bodyId = 102;
        d.name = "Ravi";

        // Method injection
        m.createDeadBody(d);

        m.getMortuaryDetails();
    }
}