class IPLRunner {

    public static void main(String[] args) {

        IPL team = new IPL();
        team.teamId = 18;
        team.teamName = "RCB";
        team.captain = "Virat Kohli";

        RCB p = new RCB();
        p.playerId = 1;
        p.playerName = "ABD";

        // Direct reference
        team.player = p;

        team.getTeamDetails();
    }
}