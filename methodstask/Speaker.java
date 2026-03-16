class Speaker{
    static boolean power = false;
    static int volume = 5;

    static void powerOn(){
        power = true;
        System.out.println("Speaker ON");
    }

    static void powerOff(){
        power = false;
        System.out.println("Speaker OFF");
    }

    static void volumeUp(){
        if(power){
            volume++;
            System.out.println("Volume: " + volume);
        }else{
            System.out.println("Turn ON Speaker first");
        }
    }
	
	static void volumeDown(){
        if(power){
            volume--;
            System.out.println("Volume: " + volume);
        }else{
            System.out.println("Turn ON Speaker first");
        }
    }
}