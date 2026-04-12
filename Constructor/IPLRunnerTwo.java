class IPLRunnerTwo {

    public static void main(String[] args) {

        RCB p = new RCB();
        p.playerId = 3;
        p.playerName = "Siraj";

        IPL team = new IPL(20, "RCB", "Rajat Patidar", p);

        team.getTeamDetails();
    }
}