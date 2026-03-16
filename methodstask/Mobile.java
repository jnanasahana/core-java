class Mobile{
    static boolean power = false;

    static void powerOn(){
        power = true;
        System.out.println("Mobile ON");
    }

    static void powerOff(){
        power = false;
        System.out.println("Mobile OFF");
    }

    static void call(){
        if(power){
            System.out.println("Calling...");
        }else{
            System.out.println("Turn ON Mobile first");
        }
    }
}