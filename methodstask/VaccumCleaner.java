class VaccumCleaner{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Vacuum Cleaner ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Vacuum Cleaner OFF");
    }

    static void cleanFloor(){
        if(power){
            System.out.println("Cleaning Floor...");
        }else{
            System.out.println("Turn ON Vacuum Cleaner first");
        }
    }
}