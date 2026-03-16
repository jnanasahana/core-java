class SmartWatch{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("SmartWatch ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("SmartWatch OFF");
    }

    static void showTime(){
        if(power){
            System.out.println("Showing Time...");
        }else{
            System.out.println("Turn ON SmartWatch first");
        }
    }
}