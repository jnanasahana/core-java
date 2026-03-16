class Fan {
    static boolean power = false;
    static int speed = 0;

    static void powerOn(){ 
	power = true; 
	System.out.println("Fan ON");
	}
	
    static void powerOff(){ 
	power = false; 
	System.out.println("Fan OFF"); 
	}

    static void speedUp(){
        if(power){
			speed++; 
			System.out.println("Fan Speed: " + speed); 
			}else{
			System.out.println("Turn ON Fan first"); 
			}
    }
}