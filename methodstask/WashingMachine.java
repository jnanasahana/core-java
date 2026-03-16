class WashingMachine{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Washing Machine ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Washing Machine OFF");
    }

    static void startWash(){
        if(power){
            System.out.println("Washing Started...");
        }else{
            System.out.println("Turn ON Machine first");
        }
    }
}