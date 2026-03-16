class HairDryer{

    static boolean power=false;
    static int speed=1;

    static void powerOn(){
        power=true;
        System.out.println("HairDryer ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("HairDryer OFF");
    }

    static void speedUp(){
        if(power){
            speed++;
            System.out.println("Speed: "+speed);
        }else{
            System.out.println("Turn ON HairDryer first");
        }
    }
}