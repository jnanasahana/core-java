class FanExecutor {
    public static void main(String[] args) {

		//----f1-----
        Fan f1 = new Fan();
        f1.fanId = 1;
		f1.brand = "Usha"; 
		f1.color = "White"; 
		f1.speed = 1;
		
		Capacitor c1 = new Capacitor();
		f1.capacitor = c1;
        c1.capacitorId = 201; 
		c1.brand = "Havells"; 
		c1.type = "Electric"; 
		c1.voltage = 220; 
		c1.working = true;
		
        f1.getFanDetails();

		//f2
        Fan f2 = new Fan();
        f2.fanId = 2;
		f2.brand = "Bajaj"; 
		f2.color = "Black"; 
		f2.speed = 2;

		Capacitor c2 = new Capacitor();
		f2.capacitor = c2;
        c2.capacitorId = 202; 
		c2.brand = "Anchor"; 
		c2.type = "Electric"; 
		c2.voltage = 221; 
		c2.working = false;
		
        f2.getFanDetails();

		//f3
        Fan f3 = new Fan();
        f3.fanId = 3; 
		f3.brand = "Orient";
		f3.color = "Brown"; 
		f3.speed = 3;
		
		Capacitor c3 = new Capacitor();
		f3.capacitor = c3;
        c3.capacitorId = 203; 
		c3.brand = "Syska"; 
		c3.type = "Electric"; 
		c3.voltage = 222; 
		c3.working = true;
		
        f3.getFanDetails();

		//f4
        Fan f4 = new Fan();
        f4.fanId = 4; 
		f4.brand = "Crompton"; 
		f4.color = "Blue"; 
		f4.speed = 4;
		
		Capacitor c4 = new Capacitor();
		f4.capacitor = c4;
        c4.capacitorId = 204;
		c4.brand = "Philips"; 
		c4.type = "Electric"; 
		c4.voltage = 223; 
		c4.working = false;
        
        f4.getFanDetails();

		//f5
        Fan f5 = new Fan();
        f5.fanId = 5; 
		f5.brand = "Usha"; 
		f5.color = "Grey"; 
		f5.speed = 5;
	
		Capacitor c5 = new Capacitor();
		f5.capacitor = c5;
        c5.capacitorId = 205; 
		c5.brand = "Havells"; 
		c5.type = "Electric"; 
		c5.voltage = 224; 
		c5.working = true;
        
        f5.getFanDetails();

		//f6
        Fan f6 = new Fan();
        f6.fanId = 6;
		f6.brand = "Bajaj";
		f6.color = "Red";
		f6.speed = 1;
		
		Capacitor c6 = new Capacitor();
		f6.capacitor = c6;
        c6.capacitorId = 206; 
		c6.brand = "Anchor"; 
		c6.type = "Electric"; 
		c6.voltage = 225; 
		c6.working = false;
      
        f6.getFanDetails();

		//f7
        Fan f7 = new Fan();
        f7.fanId = 7; 
		f7.brand = "Orient"; 
		f7.color = "White"; 
		f7.speed = 2;
		
		Capacitor c7 = new Capacitor();
		f7.capacitor = c7;
        c7.capacitorId = 207; 
		c7.brand = "Syska"; 
		c7.type = "Electric"; 
		c7.voltage = 226; 
		c7.working = true;
        
        f7.getFanDetails();

		//f8
        Fan f8 = new Fan();
        f8.fanId = 8;
		f8.brand = "Crompton"; 
		f8.color = "Black"; 
		f8.speed = 3;
		
		Capacitor c8 = new Capacitor();
		f8.capacitor = c8;
        c8.capacitorId = 208; 
		c8.brand = "Philips"; 
		c8.type = "Electric"; 
		c8.voltage = 227; 
		c8.working = false;
        
        f8.getFanDetails();

		//f9
        Fan f9 = new Fan();
        f9.fanId = 9; 
		f9.brand = "Usha";
		f9.color = "Brown"; 
		f9.speed = 4;
		
		Capacitor c9 = new Capacitor();
		f9.capacitor = c9;
        c9.capacitorId = 209;
		c9.brand = "Havells"; 
		c9.type = "Electric"; 
		c9.voltage = 228; 
		c9.working = true;
        
        f9.getFanDetails();

		//f10
        Fan f10 = new Fan();
        f10.fanId = 10; 
		f10.brand = "Bajaj"; 
		f10.color = "Blue"; 
		f10.speed = 5;
		
		Capacitor c10 = new Capacitor();
		f10.capacitor = c10;
        c10.capacitorId = 210; 
		c10.brand = "Anchor"; 
		c10.type = "Electric"; 
		c10.voltage = 229;
		c10.working = false;
       
        f10.getFanDetails();

		//f11
        Fan f11 = new Fan();
        f11.fanId = 11;
		f11.brand = "Orient";
		f11.color = "Grey"; 
		f11.speed = 1;
		
		Capacitor c11 = new Capacitor();
		f11.capacitor = c11;
        c11.capacitorId = 211; 
		c11.brand = "Syska"; 
		c11.type = "Electric"; 
		c11.voltage = 230; 
		c11.working = true;
        
        f11.getFanDetails();

		//f12
        Fan f12 = new Fan();
        f12.fanId = 12; 
		f12.brand = "Crompton"; 
		f12.color = "Red";
		f12.speed = 2;
		
		Capacitor c12 = new Capacitor();
		f12.capacitor = c12;
        c12.capacitorId = 212;
		c12.brand = "Philips"; 
		c12.type = "Electric"; 
		c12.voltage = 231; 
		c12.working = false;
        
        f12.getFanDetails();

		//f13
        Fan f13 = new Fan();
        f13.fanId = 13; 
		f13.brand = "Usha"; 
		f13.color = "White";
		f13.speed = 3;
		
		Capacitor c13 = new Capacitor();
		f13.capacitor = c13;
        c13.capacitorId = 213; 
		c13.brand = "Havells"; 
		c13.type = "Electric"; 
		c13.voltage = 232; 
		c13.working = true;
        
        f13.getFanDetails();

		//f14
        Fan f14 = new Fan();
        f14.fanId = 14; 
		f14.brand = "Bajaj";
		f14.color = "Black"; 
		f14.speed = 4;
		
		Capacitor c14 = new Capacitor();
		f14.capacitor = c14;
        c14.capacitorId = 214; 
		c14.brand = "Anchor"; 
		c14.type = "Electric"; 
		c14.voltage = 233; 
		c14.working = false;
        
        f14.getFanDetails();

		//f15
        Fan f15 = new Fan();
        f15.fanId = 15; 
		f15.brand = "Orient"; 
		f15.color = "Brown"; 
		f15.speed = 5;
		
		Capacitor c15 = new Capacitor();
		f15.capacitor = c15;
        c15.capacitorId = 215; 
		c15.brand = "Syska"; 
		c15.type = "Electric"; 
		c15.voltage = 234; 
		c15.working = true;
        
        f15.getFanDetails();

		//f16
        Fan f16 = new Fan();
        f16.fanId = 16; 
		f16.brand = "Crompton"; 
		f16.color = "Blue"; 
		f16.speed = 1;
		
		Capacitor c16 = new Capacitor();
		f16.capacitor = c16;
        c16.capacitorId = 216; 
		c16.brand = "Philips"; 
		c16.type = "Electric"; 
		c16.voltage = 235; 
		c16.working = false;
        
        f16.getFanDetails();

		//f17
        Fan f17 = new Fan();
        f17.fanId = 17; 
		f17.brand = "Usha"; 
		f17.color = "Grey"; 
		f17.speed = 2;
		
		Capacitor c17 = new Capacitor();
		f17.capacitor = c17;
        c17.capacitorId = 217; 
		c17.brand = "Havells"; 
		c17.type = "Electric"; 
		c17.voltage = 236; 
		c17.working = true;
        
        f17.getFanDetails();

		//f18
        Fan f18 = new Fan();
        f18.fanId = 18; 
		f18.brand = "Bajaj"; 
		f18.color = "Red"; 
		f18.speed = 3;
		
		Capacitor c18 = new Capacitor();
		f18.capacitor = c18;
        c18.capacitorId = 218; 
		c18.brand = "Anchor"; 
		c18.type = "Electric"; 
		c18.voltage = 237; 
		c18.working = false;
        
        f18.getFanDetails();

		//f19
        Fan f19 = new Fan();
        f19.fanId = 19; 
		f19.brand = "Orient"; 
		f19.color = "White"; 
		f19.speed = 4;
		
		Capacitor c19 = new Capacitor();
		f19.capacitor = c19;
        c19.capacitorId = 219; 
		c19.brand = "Syska"; 
		c19.type = "Electric"; 
		c19.voltage = 238; 
		c19.working = true;
        
        f19.getFanDetails();

		//20
        Fan f20 = new Fan();
        f20.fanId = 20;
		f20.brand = "Crompton"; 
		f20.color = "Black"; 
		f20.speed = 5;
		
		Capacitor c20 = new Capacitor();
		f20.capacitor = c20;
        c20.capacitorId = 220; 
		c20.brand = "Philips"; 
		c20.type = "Electric"; 
		c20.voltage = 239; 
		c20.working = false;
       
        f20.getFanDetails();

    }
}