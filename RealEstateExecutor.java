class RealEstateExecutor {
    public static void main(String[] args) {
        
        // re1
        RealEstate re1 = new RealEstate();
        re1.agencyName = "Brigade Group"; 
		re1.agentName = "Suresh"; 
		re1.licenseNumber = "L001"; 
		re1.commissionRate = 2.0;
		
        Property p1 = new Property();
		re1.property = p1; 
		p1.propertyType = "Apartment";
		p1.location = "Whitefield";
		p1.areaSqFt = 1200; 
		p1.price = 8500000; 
		p1.isReadyToMove = true;
      
		re1.showAgencyDetails();

        // re2
        RealEstate re2 = new RealEstate();
        re2.agencyName = "Prestige Estates"; 
		re2.agentName = "Mahesh"; 
		re2.licenseNumber = "L002"; 
		re2.commissionRate = 2.5;
		
        Property p2 = new Property();
		re2.property = p2; 
		p2.propertyType = "Villa"; 
		p2.location = "Sarjapur"; 
		p2.areaSqFt = 3500; 
		p2.price = 45000000; 
		p2.isReadyToMove = false;
        
		re2.showAgencyDetails();

        // re3
        RealEstate re3 = new RealEstate();
        re3.agencyName = "Sobha Ltd"; 
		re3.agentName = "Ramesh"; 
		re3.licenseNumber = "L003"; 
		re3.commissionRate = 1.5;
		
        Property p3 = new Property();
		re3.property = p3; 
		p3.propertyType = "Penthouse"; 
		p3.location = "Hebbal"; 
		p3.areaSqFt = 4000; 
		p3.price = 60000000;
		p3.isReadyToMove = true;
        
		re3.showAgencyDetails();

        // re4
        RealEstate re4 = new RealEstate();
        re4.agencyName = "Puravankara"; 
		re4.agentName = "Anil"; 
		re4.licenseNumber = "L004"; 
		re4.commissionRate = 3.0;
		
        Property p4 = new Property();
		re4.property = p4; 
		p4.propertyType = "Plot"; 
		p4.location = "Devenahalli"; 
		p4.areaSqFt = 2400; 
		p4.price = 9000000; 
		p4.isReadyToMove = true;
        
		re4.showAgencyDetails();

        // re5
        RealEstate re5 = new RealEstate();
        re5.agencyName = "Godrej Properties";
		re5.agentName = "Sunil"; 
		re5.licenseNumber = "L005";
		re5.commissionRate = 2.0;
		
        Property p5 = new Property();       
		re5.property = p5; 
		p5.propertyType = "Studio"; 
		p5.location = "Electronic City"; 
		p5.areaSqFt = 600; 
		p5.price = 4500000; 
		p5.isReadyToMove = true;
		
		re5.showAgencyDetails();

        // re6
        RealEstate re6 = new RealEstate();
        re6.agencyName = "DLF Homes";
		re6.agentName = "Vikram"; 
		re6.licenseNumber = "L006"; 
		re6.commissionRate = 2.2;
		
        Property p6 = new Property();
		re6.property = p6; 
		p6.propertyType = "Duplex"; 
		p6.location = "Gurgaon"; 
		p6.areaSqFt = 2800; 
		p6.price = 32000000; 
		p6.isReadyToMove = false;

		re6.showAgencyDetails();

        // re7
        RealEstate re7 = new RealEstate();
        re7.agencyName = "Lodha Group"; 
		re7.agentName = "Karan"; 
		re7.licenseNumber = "L007"; 
		re7.commissionRate = 2.8;
		
        Property p7 = new Property();
        re7.property = p7; 		
		p7.propertyType = "Luxury Flat"; 
		p7.location = "Mumbai"; 
		p7.areaSqFt = 1800; 
		p7.price = 75000000; 
		p7.isReadyToMove = true;

		re7.showAgencyDetails();

        // re8
        RealEstate re8 = new RealEstate();
        re8.agencyName = "Tata Housing"; 
		re8.agentName = "Naveen"; 
		re8.licenseNumber = "L008"; 
		re8.commissionRate = 1.8;
		
        Property p8 = new Property();
        re8.property = p8; 		
		p8.propertyType = "Row House";
		p8.location = "Kolkata"; 
		p8.areaSqFt = 2200; 
		p8.price = 12000000; 
		p8.isReadyToMove = true;
		
		re8.showAgencyDetails();

        // re9
        RealEstate re9 = new RealEstate();
        re9.agencyName = "Hiranandani";
		re9.agentName = "Sameer"; 
		re9.licenseNumber = "L009"; 
		re9.commissionRate = 2.5;
		
        Property p9 = new Property();
		re9.property = p9; 
		p9.propertyType = "Office Space"; 
		p9.location = "Powai"; 
		p9.areaSqFt = 1000; 
		p9.price = 25000000; 
		p9.isReadyToMove = true;
		
		re9.showAgencyDetails();

        // re10
        RealEstate re10 = new RealEstate();
        re10.agencyName = "Kolte Patil"; 
		re10.agentName = "Amit"; 
		re10.licenseNumber = "L010"; 
		re10.commissionRate = 2.1;
		
		
        Property p10 = new Property();
		re10.property = p10; 
		p10.propertyType = "Apartment"; 
		p10.location = "Pune"; 
		p10.areaSqFt = 1100; 
		p10.price = 7000000; 
		p10.isReadyToMove = true;
        
		re10.showAgencyDetails();

        // re11
        RealEstate re11 = new RealEstate();
        re11.agencyName = "Shapoorji"; 
		re11.agentName = "Rahul"; 
		re11.licenseNumber = "L011"; 
		re11.commissionRate = 2.0;
		
        Property p11 = new Property();
		re11.property = p11; 
		p11.propertyType = "Condo"; 
		p11.location = "Chennai"; 
		p11.areaSqFt = 1400; 
		p11.price = 9500000; 
		p11.isReadyToMove = false;
        
		re11.showAgencyDetails();

        // re12
        RealEstate re12 = new RealEstate();
        re12.agencyName = "Omaxe";
		re12.agentName = "Rohit"; 
		re12.licenseNumber = "L012"; 
		re12.commissionRate = 2.4;
		
        Property p12 = new Property(); 
		re12.property = p12; 
		p12.propertyType = "Villa"; 
		p12.location = "Chandigarh"; 
		p12.areaSqFt = 3000; 
		p12.price = 28000000; 
		p12.isReadyToMove = true;
        
		re12.showAgencyDetails();

        // re13
        RealEstate re13 = new RealEstate();
        re13.agencyName = "Sikka Group"; 
		re13.agentName = "Varun"; 
		re13.licenseNumber = "L013";
		re13.commissionRate = 3.2;
		
        Property p13 = new Property(); 
		re13.property = p13;
		p13.propertyType = "Retail Shop"; 
		p13.location = "Noida"; 
		p13.areaSqFt = 500; 
		p13.price = 15000000; 
		p13.isReadyToMove = true;
        
		re13.showAgencyDetails();

        // re14
        RealEstate re14 = new RealEstate();
        re14.agencyName = "Salarpuria"; 
		re14.agentName = "Vijay"; 
		re14.licenseNumber = "L014"; 
		re14.commissionRate = 2.0;
		
        Property p14 = new Property(); 
		re14.property = p14; 
		p14.propertyType = "Office"; 
		p14.location = "Indiranagar"; 
		p14.areaSqFt = 2500; 
		p14.price = 50000000; 
		p14.isReadyToMove = true;
        
		re14.showAgencyDetails();

        // re15
        RealEstate re15 = new RealEstate();
        re15.agencyName = "Shriram Properties"; 
		re15.agentName = "Ganesh"; 
		re15.licenseNumber = "L015"; 
		re15.commissionRate = 1.9;
		
        Property p15 = new Property();
		re15.property = p15; 		
		p15.propertyType = "Budget Flat"; 
		p15.location = "Mysuru";
		p15.areaSqFt = 900; 
		p15.price = 3500000; 
		p15.isReadyToMove = true;
        
		re15.showAgencyDetails();

        // re16
        RealEstate re16 = new RealEstate();
        re16.agencyName = "Century Real Estate"; 
		re16.agentName = "Deepak"; 
		re16.licenseNumber = "L016"; 
		re16.commissionRate = 2.5;
		
        Property p16 = new Property(); 
		re16.property = p16; 
		p16.propertyType = "Farmhouse";
		p16.location = "Kanakapura"; 
		p16.areaSqFt = 10000; 
		p16.price = 20000000;
		p16.isReadyToMove = true;
        
		re16.showAgencyDetails();

        // re17
        RealEstate re17 = new RealEstate();
        re17.agencyName = "Mahindra Lifespaces"; 
		re17.agentName = "Sanjay"; 
		re17.licenseNumber = "L017";
		re17.commissionRate = 2.3;
		
        Property p17 = new Property(); 
		re17.property = p17; 
		p17.propertyType = "Apartment"; 
		p17.location = "Nagpur"; 
		p17.areaSqFt = 1350; 
		p17.price = 6500000; 
		p17.isReadyToMove = false;
        
		re17.showAgencyDetails();

        // re18
        RealEstate re18 = new RealEstate();
        re18.agencyName = "Kalpataru"; 
		re18.agentName = "Abhishek"; 
		re18.licenseNumber = "L018"; 
		re18.commissionRate = 2.7;
		
        Property p18 = new Property(); 
		re18.property = p18; 
		p18.propertyType = "Bunglow"; 
		p18.location = "Thane"; 
		p18.areaSqFt = 4500; 
		p18.price = 90000000; 
		p18.isReadyToMove = true;
        
		re18.showAgencyDetails();

        // re19
        RealEstate re19 = new RealEstate();
        re19.agencyName = "Rustomjee"; 
		re19.agentName = "Piyush"; 
		re19.licenseNumber = "L019"; 
		re19.commissionRate = 2.9;
		
        Property p19 = new Property(); 
		re19.property = p19;
		p19.propertyType = "Flat"; 
		p19.location = "Dadar"; 
		p19.areaSqFt = 1100;
		p19.price = 40000000; 
		p19.isReadyToMove = true;
         
		re19.showAgencyDetails();

        // re20
        RealEstate re20 = new RealEstate();
        re20.agencyName = "Mantra Properties"; 
		re20.agentName = "Harish"; 
		re20.licenseNumber = "L020"; 
		re20.commissionRate = 1.7;
		
        Property p20 = new Property(); 
		re20.property = p20;
		p20.propertyType = "1BHK"; 
		p20.location = "Hadapsar"; 
		p20.areaSqFt = 550; 
		p20.price = 3800000; 
		p20.isReadyToMove = true;
         
		re20.showAgencyDetails();

        // re21
        RealEstate re21 = new RealEstate();
        re21.agencyName = "Phoenix Mills"; 
		re21.agentName = "Zaid"; 
		re21.licenseNumber = "L021"; 
		re21.commissionRate = 3.5;
		
        Property p21 = new Property(); 
		re21.property = p21; 
		p21.propertyType = "Commercial";
		p21.location = "Malleshwaram"; 
		p21.areaSqFt = 5000; 
		p21.price = 100000000; 
		p21.isReadyToMove = true;
		
		re21.showAgencyDetails();

        // re22
        RealEstate re22 = new RealEstate();
        re22.agencyName = "Gera Developments"; 
		re22.agentName = "Pranav"; 
		re22.licenseNumber = "L022"; 
		re22.commissionRate = 2.1;
		
        Property p22 = new Property(); 
		re22.property = p22; 
		p22.propertyType = "Smart Home"; 
		p22.location = "Wakad"; 
		p22.areaSqFt = 1250; 
		p22.price = 8800000; 
		p22.isReadyToMove = false;
        
		re22.showAgencyDetails();

        // re23
        RealEstate re23 = new RealEstate();
        re23.agencyName = "Assetz Group"; 
		re23.agentName = "Yash"; 
		re23.licenseNumber = "L023"; 
		re23.commissionRate = 2.6;
		
        Property p23 = new Property(); 
		re23.property = p23; 
		p23.propertyType = "Eco Home"; 
		p23.location = "Bagalur"; 
		p23.areaSqFt = 1600;
		p23.price = 11000000; 
		p23.isReadyToMove = true;
        
		re23.showAgencyDetails();

        // re24
        RealEstate re24 = new RealEstate();
        re24.agencyName = "Embassy Group"; 
		re24.agentName = "Siddharth"; 
		re24.licenseNumber = "L024"; 
		re24.commissionRate = 2.8;
		
        Property p24 = new Property(); 
		re24.property = p24; 
		p24.propertyType = "Golf Villa"; 
		p24.location = "Nandi Hills"; 
		p24.areaSqFt = 5000; 
		p24.price = 80000000; 
		p24.isReadyToMove = true;
        
		re24.showAgencyDetails();

        // re25
        RealEstate re25 = new RealEstate();
        re25.agencyName = "Total Environment";
		re25.agentName = "Aditya"; 
		re25.licenseNumber = "L025"; 
		re25.commissionRate = 2.0;
		
        Property p25 = new Property(); 
		re25.property = p25; 
		p25.propertyType = "Terrace House"; 
		p25.location = "Yelahanka"; 
		p25.areaSqFt = 3200; 
		p25.price = 55000000; 
		p25.isReadyToMove = false;
        
		re25.showAgencyDetails();

        // re26
        RealEstate re26 = new RealEstate();
        re26.agencyName = "Maniratnam"; 
		re26.agentName = "Mani"; 
		re26.licenseNumber = "L026"; 
		re26.commissionRate = 1.2;
		
        Property p26 = new Property(); 
		re26.property = p26;
		p26.propertyType = "Cottage"; 
		p26.location = "Ooty"; 
		p26.areaSqFt = 1500; 
		p26.price = 7000000; 
		p26.isReadyToMove = true;
         
		re26.showAgencyDetails();

        // re27
        RealEstate re27 = new RealEstate();
        re27.agencyName = "Urban Space";
		re27.agentName = "Arjun"; 
		re27.licenseNumber = "L027"; 
		re27.commissionRate = 2.4;
		
        Property p27 = new Property(); 
		re27.property = p27;
		p27.propertyType = "Loft"; 
		p27.location = "Koramangala";
		p27.areaSqFt = 1200; 
		p27.price = 12000000; 
		p27.isReadyToMove = true;
         
		re27.showAgencyDetails();

        // re28
        RealEstate re28 = new RealEstate();
        re28.agencyName = "Skyline"; 
		re28.agentName = "Farhan";
		re28.licenseNumber = "L028"; 
		re28.commissionRate = 3.1;
		
        Property p28 = new Property(); 
		re28.property = p28; 
		p28.propertyType = "Warehouse"; 
		p28.location = "Peenya"; 
		p28.areaSqFt = 15000; 
		p28.price = 35000000; 
		p28.isReadyToMove = true;
       
		re28.showAgencyDetails();

        // re29
        RealEstate re29 = new RealEstate();
        re29.agencyName = "Green City"; 
		re29.agentName = "Ismail";
		re29.licenseNumber = "L029"; 
		re29.commissionRate = 1.0;
		
        Property p29 = new Property(); 
		re29.property = p29;
		p29.propertyType = "Plot"; 
		p29.location = "Hoskote"; 
		p29.areaSqFt = 1200; 
		p29.price = 3000000; 
		p29.isReadyToMove = true;
        
		re29.showAgencyDetails();
    }
}