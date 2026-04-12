class Military {

    String weaponNames[] = new String[21];
    int index;

    public boolean addweaponNames(String weapon) {

        boolean isAdded = false;

        if (index < weaponNames.length) {

            if (weapon != null && !weapon.isEmpty()) {
                weaponNames[index++] = weapon;
                isAdded = true;
            } else {
                System.out.println("Weapon is invalid");
            }

        } else {
            System.out.println("Military storage is full...");
        }

        return isAdded;
    }

    public void getMilitaryDetails() {
        for (String weapon : weaponNames) {
            System.out.println(weapon);
        }
    }
}