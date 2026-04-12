class IPLRunnerOne {

    public static void main(String[] args) {

        IPL team = new IPL();
        team.teamId = 19;
        team.teamName = "RCB";
        team.captain = "Faf du Plessis";

        RCB p = new RCB();
        p.playerId = 2;
        p.playerName = "Maxwell";

        team.createPlayer(p);

        team.getTeamDetails();
    }
}