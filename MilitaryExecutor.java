class MilitaryExecutor {

    public static void main(String[] args){

        Military ref = new Military();

        boolean added = ref.addweaponNames("Gun");
        System.out.println(added);

        added = ref.addweaponNames("Rifle");
        System.out.println(added);

        added = ref.addweaponNames("Missile");
        System.out.println(added);

        added = ref.addweaponNames("Tank");
        System.out.println(added);

        added = ref.addweaponNames("Grenade");
        System.out.println(added);

        added = ref.addweaponNames("Pistol");
        System.out.println(added);

        added = ref.addweaponNames("Sniper");
        System.out.println(added);

        added = ref.addweaponNames("Rocket Launcher");
        System.out.println(added);

        added = ref.addweaponNames("Machine Gun");
        System.out.println(added);

        added = ref.addweaponNames("Submarine Missile");
        System.out.println(added);

        added = ref.addweaponNames("Drone");
        System.out.println(added);

        added = ref.addweaponNames("Warship");
        System.out.println(added);

        added = ref.addweaponNames("Fighter Jet");
        System.out.println(added);

        added = ref.addweaponNames("Helicopter Gunship");
        System.out.println(added);

        added = ref.addweaponNames("Torpedo");
        System.out.println(added);

        added = ref.addweaponNames("Cannon");
        System.out.println(added);

        added = ref.addweaponNames("Ballistic Missile");
        System.out.println(added);

        added = ref.addweaponNames("Nuclear Missile");
        System.out.println(added);

        added = ref.addweaponNames("Laser Weapon");
        System.out.println(added);

        added = ref.addweaponNames("Railgun");
        System.out.println(added);

        added = ref.addweaponNames("Defense System");
        System.out.println(added);

        added = ref.addweaponNames("Extra Weapon");
        System.out.println(added);

        ref.getMilitaryDetails();
    }
}