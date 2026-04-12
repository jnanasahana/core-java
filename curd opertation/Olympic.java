class Olympic {

    String[] sportNames = new String[11];
    int index;

    public boolean addSport(String sport) {
        if (index < sportNames.length && sport != null && !sport.isEmpty()) {
            sportNames[index++] = sport;
            return true;
        }
        return false;
    }

    public void getSports() {
        for (String s : sportNames) {
            if (s != null)
                System.out.println(s);
        }
    }
}