class IronBox{

    static boolean power=false;
    static int heat=1;

    static void powerOn(){
        power=true;
        System.out.println("IronBox ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("IronBox OFF");
    }

    static void increaseHeat(){
        if(power){
            heat++;
            System.out.println("Heat Level: "+heat);
        }else{
            System.out.println("Turn ON IronBox first");
        }
    }
}