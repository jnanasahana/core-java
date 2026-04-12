class IPL {

    int teamId;
    String teamName;
    String captain;
    RCB player; // changed from Player → RCB

    IPL() {
    }

    IPL(int teamId, String teamName, String captain, RCB player) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.captain = captain;
        this.player = player;
    }

    public void getTeamDetails() {
        System.out.println("Team Id: " + teamId);
        System.out.println("Team Name: " + teamName);
        System.out.println("Captain: " + captain);

        player.getPlayerDetails(); // no if condition
    }

    public boolean createPlayer(RCB player) {
        this.player = player;
        return true;
    }
}