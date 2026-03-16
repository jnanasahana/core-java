class Projector{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Projector ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Projector OFF");
    }

    static void displayScreen(){
        if(power){
            System.out.println("Displaying Screen...");
        }else{
            System.out.println("Turn ON Projector first");
        }
    }
}