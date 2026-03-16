class GamingConsole{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Gaming Console ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Gaming Console OFF");
    }

    static void playGame(){
        if(power){
            System.out.println("Game Started...");
        }else{
            System.out.println("Turn ON Console first");
        }
    }
}