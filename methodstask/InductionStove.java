class InductionStove{

    static boolean power=false;

    static void powerOn(){
        power=true;
        System.out.println("Induction Stove ON");
    }

    static void powerOff(){
        power=false;
        System.out.println("Induction Stove OFF");
    }

    static void cookFood(){
        if(power){
            System.out.println("Cooking Food...");
        }else{
            System.out.println("Turn ON Stove first");
        }
    }
}