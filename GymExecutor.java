class GymExecutor {
    public static void main(String[] args) {
        
        // g1
        Gym g1 = new Gym();
        g1.gymName = "Cult Fit";
        g1.location = "JP Nagar";
        g1.monthlyMembership = 3500;
        g1.hasSteamBath = true;
        g1.totalEquipmentCount = 45;
		
        Trainer t1 = new Trainer();
		g1.trainer = t1;
        t1.trainerName = "Rohan Das";
        t1.certification = "ACE";
        t1.experienceYears = 5;
        t1.specialization = "CrossFit";
        t1.personalTrainingFee = 5000;
        
        g1.showGymDetails();

        // g2
        Gym g2 = new Gym();
        g2.gymName = "Gold's Gym";
        g2.location = "Indiranagar";
        g2.monthlyMembership = 5000;
        g2.hasSteamBath = true;
        g2.totalEquipmentCount = 100;
		
        Trainer t2 = new Trainer();
		g2.trainer = t2;
        t2.trainerName = "Vikram Singh";
        t2.certification = "Gold's Cert";
        t2.experienceYears = 10;
        t2.specialization = "Bodybuilding";
        t2.personalTrainingFee = 8000;
        
        g2.showGymDetails();

        // g3
        Gym g3 = new Gym();
        g3.gymName = "Anytime Fitness";
        g3.location = "Koramangala";
        g3.monthlyMembership = 3000;
        g3.hasSteamBath = false;
        g3.totalEquipmentCount = 35;
		
        Trainer t3 = new Trainer();
		g3.trainer = t3;
        t3.trainerName = "Sneha Kapur";
        t3.certification = "NASM";
        t3.experienceYears = 4;
        t3.specialization = "Weight Loss";
        t3.personalTrainingFee = 4500;
        
        g3.showGymDetails();

        // g4
        Gym g4 = new Gym();
        g4.gymName = "Snap Fitness";
        g4.location = "HSR Layout";
        g4.monthlyMembership = 2500;
        g4.hasSteamBath = false;
        g4.totalEquipmentCount = 30;
		
        Trainer t4 = new Trainer();
		g4.trainer = t4;
        t4.trainerName = "Arjun Reddy";
        t4.certification = "ISSA";
        t4.experienceYears = 7;
        t4.specialization = "Strength Training";
        t4.personalTrainingFee = 6000;
        
        g4.showGymDetails();

        // g5
        Gym g5 = new Gym();
        g5.gymName = "Talwalkars";
        g5.location = "Jayanagar";
        g5.monthlyMembership = 4000;
        g5.hasSteamBath = true;
        g5.totalEquipmentCount = 60;
		
        Trainer t5 = new Trainer();
		g5.trainer = t5;
        t5.trainerName = "Priya Nair";
        t5.certification = "Yoga Alliance";
        t5.experienceYears = 6;
        t5.specialization = "Yoga/Flexibility";
        t5.personalTrainingFee = 5500;
        
        g5.showGymDetails();

        // g6
        Gym g6 = new Gym();
        g6.gymName = "Powerhouse Gym";
        g6.location = "Whitefield";
        g6.monthlyMembership = 4500;
        g6.hasSteamBath = true;
        g6.totalEquipmentCount = 80;
		
        Trainer t6 = new Trainer();
		g6.trainer = t6;
        t6.trainerName = "Manish Pandey";
        t6.certification = "NSCA";
        t6.experienceYears = 8;
        t6.specialization = "Powerlifting";
        t6.personalTrainingFee = 7000;
        
        g6.showGymDetails();

        // g7
        Gym g7 = new Gym();
        g7.gymName = "Fitness First";
        g7.location = "MG Road";
        g7.monthlyMembership = 6000;
        g7.hasSteamBath = true;
        g7.totalEquipmentCount = 120;
		
        Trainer t7 = new Trainer();
		g7.trainer = t7;
        t7.trainerName = "Zaid Khan";
        t7.certification = "REPs India";
        t7.experienceYears = 12;
        t7.specialization = "Functional Training";
        t7.personalTrainingFee = 10000;
        
        g7.showGymDetails();

        // g8
        Gym g8 = new Gym();
        g8.gymName = "Iron Paradise";
        g8.location = "Hebbal";
        g8.monthlyMembership = 2000;
        g8.hasSteamBath = false;
        g8.totalEquipmentCount = 50;
		
        Trainer t8 = new Trainer();
		g8.trainer = t8;
        t8.trainerName = "Suresh Raina";
        t8.certification = "Local Cert";
        t8.experienceYears = 3;
        t8.specialization = "General Fitness";
        t8.personalTrainingFee = 3000;
        
        g8.showGymDetails();

        // g9
        Gym g9 = new Gym();
        g9.gymName = "Oxyfit";
        g9.location = "BTM Layout";
        g9.monthlyMembership = 1800;
        g9.hasSteamBath = false;
        g9.totalEquipmentCount = 25;
		
        Trainer t9 = new Trainer();
		g9.trainer = t9;
        t9.trainerName = "Kavita Rao";
        t9.certification = "Zumba Academy";
        t9.experienceYears = 5;
        t9.specialization = "Zumba/Cardio";
        t9.personalTrainingFee = 4000;
        
        g9.showGymDetails();

        // g10
        Gym g10 = new Gym();
        g10.gymName = "The Gym Health Planet";
        g10.location = "Electronic City";
        g10.monthlyMembership = 2800;
        g10.hasSteamBath = true;
        g10.totalEquipmentCount = 40;
		
        Trainer t10 = new Trainer();
		g10.trainer = t10;
        t10.trainerName = "Amit Shah";
        t10.certification = "K11";
        t10.experienceYears = 9;
        t10.specialization = "Nutrition/Fat Loss";
        t10.personalTrainingFee = 7500;
        
        g10.showGymDetails();

        // g11
        Gym g11 = new Gym();
        g11.gymName = "Muscle Mania";
        g11.location = "Bannerghatta";
        g11.monthlyMembership = 2200;
        g11.hasSteamBath = false;
        g11.totalEquipmentCount = 55;
		
        Trainer t11 = new Trainer();
		g11.trainer = t11;
        t11.trainerName = "Rahul Dravid";
        t11.certification = "Fitness First";
        t11.experienceYears = 15;
        t11.specialization = "Athletic Performance";
        t11.personalTrainingFee = 9000;
        
        g11.showGymDetails();

        // g12
        Gym g12 = new Gym();
        g12.gymName = "F45 Training";
        g12.location = "Sadashivnagar";
        g12.monthlyMembership = 5500;
        g12.hasSteamBath = false;
        g12.totalEquipmentCount = 20;
		
        Trainer t12 = new Trainer();
		g12.trainer = t12;
        t12.trainerName = "Alia Singh";
        t12.certification = "F45 Academy";
        t12.experienceYears = 3;
        t12.specialization = "HIIT";
        t12.personalTrainingFee = 12000;
        
        g12.showGymDetails();

        // g13
        Gym g13 = new Gym();
        g13.gymName = "UFC Gym";
        g13.location = "Cunningham Road";
        g13.monthlyMembership = 7000;
        g13.hasSteamBath = true;
        g13.totalEquipmentCount = 150;
		
        Trainer t13 = new Trainer();
		g13.trainer = t13;
        t13.trainerName = "Conor M";
        t13.certification = "BJJ Black Belt";
        t13.experienceYears = 20;
        t13.specialization = "MMA";
        t13.personalTrainingFee = 15000;
        
        g13.showGymDetails();

        // g14
        Gym g14 = new Gym();
        g14.gymName = "Fit4Life";
        g14.location = "Rajajinagar";
        g14.monthlyMembership = 1500;
        g14.hasSteamBath = false;
        g14.totalEquipmentCount = 15;
		
        Trainer t14 = new Trainer();
		g14.trainer = t14;
        t14.trainerName = "Santhosh J";
        t14.certification = "State Level";
        t14.experienceYears = 2;
        t14.specialization = "Basic Cardio";
        t14.personalTrainingFee = 2000;
        
        g14.showGymDetails();

        // g15
        Gym g15 = new Gym();
        g15.gymName = "Titanium Fitness";
        g15.location = "Malleshwaram";
        g15.monthlyMembership = 3200;
        g15.hasSteamBath = true;
        g15.totalEquipmentCount = 45;
		
        Trainer t15 = new Trainer();
		g15.trainer = t15;
        t15.trainerName = "Deepak Chaurasia";
        t15.certification = "ACE";
        t15.experienceYears = 6;
        t15.specialization = "Endurance";
        t15.personalTrainingFee = 5000;
        
        g15.showGymDetails();

        // g16
        Gym g16 = new Gym();
        g16.gymName = "Spartan Gym";
        g16.location = "Marathahalli";
        g16.monthlyMembership = 2000;
        g16.hasSteamBath = false;
        g16.totalEquipmentCount = 60;
		
        Trainer t16 = new Trainer();
		g16.trainer = t16;
        t16.trainerName = "Leonidas G";
        t16.certification = "Hardcore Cert";
        t16.experienceYears = 10;
        t16.specialization = "Calisthenics";
        t16.personalTrainingFee = 4000;
        
        g16.showGymDetails();

        // g17
        Gym g17 = new Gym();
        g17.gymName = "Bodyline";
        g17.location = "Kalyan Nagar";
        g17.monthlyMembership = 2700;
        g17.hasSteamBath = true;
        g17.totalEquipmentCount = 38;
		
        Trainer t17 = new Trainer();
		g17.trainer = t17;
        t17.trainerName = "Sumit Vyas";
        t17.certification = "NASM";
        t17.experienceYears = 4;
        t17.specialization = "Mobility";
        t17.personalTrainingFee = 4500;
        
        g17.showGymDetails();

        // g18
        Gym g18 = new Gym();
        g18.gymName = "Evolve Fitness";
        g18.location = "Sanjay Nagar";
        g18.monthlyMembership = 2900;
        g18.hasSteamBath = false;
        g18.totalEquipmentCount = 42;
		
        Trainer t18 = new Trainer();
		g18.trainer = t18;
        t18.trainerName = "Nisha Rawat";
        t18.certification = "Pilates Inst";
        t18.experienceYears = 7;
        t18.specialization = "Pilates";
        t18.personalTrainingFee = 8000;
        
        g18.showGymDetails();

        // g19
        Gym g19 = new Gym();
        g19.gymName = "Viking Gym";
        g19.location = "Vidyaranyapura";
        g19.monthlyMembership = 1200;
        g19.hasSteamBath = false;
        g19.totalEquipmentCount = 20;
		
        Trainer t19 = new Trainer();
		g19.trainer = t19;
        t19.trainerName = "Harsha Vardhan";
        t19.certification = "None";
        t19.experienceYears = 1;
        t19.specialization = "Kettlebell";
        t19.personalTrainingFee = 1500;
        
        g19.showGymDetails();

        // g20
        Gym g20 = new Gym();
        g20.gymName = "Universal Fitness";
        g20.location = "Sahakar Nagar";
        g20.monthlyMembership = 3800;
        g20.hasSteamBath = true;
        g20.totalEquipmentCount = 70;
		
        Trainer t20 = new Trainer();
		g20.trainer = t20;
        t20.trainerName = "John Abraham";
        t20.certification = "Pro Muscle";
        t20.experienceYears = 20;
        t20.specialization = "Hypertrophy";
        t20.personalTrainingFee = 25000;
        
        g20.showGymDetails();

        // g21
        Gym g21 = new Gym();
        g21.gymName = "Zest Fitness";
        g21.location = "Basavanagudi";
        g21.monthlyMembership = 2400;
        g21.hasSteamBath = false;
        g21.totalEquipmentCount = 30;
		
        Trainer t21 = new Trainer();
		g21.trainer = t21;
        t21.trainerName = "Divya P";
        t21.certification = "Aerobics Cert";
        t21.experienceYears = 5;
        t21.specialization = "Aerobics";
        t21.personalTrainingFee = 3500;
        
        g21.showGymDetails();

        // g22
        Gym g22 = new Gym();
        g22.gymName = "Reborn Gym";
        g22.location = "Vijay Nagar";
        g22.monthlyMembership = 2600;
        g22.hasSteamBath = true;
        g22.totalEquipmentCount = 48;
		
        Trainer t22 = new Trainer();
		g22.trainer = t22;
        t22.trainerName = "Karthik A";
        t22.certification = "K11";
        t22.experienceYears = 3;
        t22.specialization = "Posture Correction";
        t22.personalTrainingFee = 4000;
        
        g22.showGymDetails();

        // g23
        Gym g23 = new Gym();
        g23.gymName = "Alpha Fit";
        g23.location = "Yelahanka";
        g23.monthlyMembership = 3300;
        g23.hasSteamBath = true;
        g23.totalEquipmentCount = 52;
		
        Trainer t23 = new Trainer();
		g23.trainer = t23;
        t23.trainerName = "Sagar Mane";
        t23.certification = "ISSA";
        t23.experienceYears = 6;
        t23.specialization = "Strongman";
        t23.personalTrainingFee = 6500;
        
        g23.showGymDetails();

        // g24
        Gym g24 = new Gym();
        g24.gymName = "Element Gym";
        g24.location = "Frazer Town";
        g24.monthlyMembership = 4200;
        g24.hasSteamBath = true;
        g24.totalEquipmentCount = 65;
		
        Trainer t24 = new Trainer();
		g24.trainer = t24;
        t24.trainerName = "Imran Khan";
        t24.certification = "REPs";
        t24.experienceYears = 11;
        t24.specialization = "Boxing";
        t24.personalTrainingFee = 8500;
        
        g24.showGymDetails();

        // g25
        Gym g25 = new Gym();
        g25.gymName = "Oxygen Zone";
        g25.location = "Ulsoor";
        g25.monthlyMembership = 3000;
        g25.hasSteamBath = false;
        g25.totalEquipmentCount = 40;
		
        Trainer t25 = new Trainer();
		g25.trainer = t25;
        t25.trainerName = "Lokesh Kumar";
        t25.certification = "ACE";
        t25.experienceYears = 4;
        t25.specialization = "Marathon Prep";
        t25.personalTrainingFee = 4800;
        
        g25.showGymDetails();

        // g26
        Gym g26 = new Gym();
        g26.gymName = "Legacy Gym";
        g26.location = "RT Nagar";
        g26.monthlyMembership = 2800;
        g26.hasSteamBath = true;
        g26.totalEquipmentCount = 35;
		
        Trainer t26 = new Trainer();
		g26.trainer = t26;
        t26.trainerName = "Prashanth Neel";
        t26.certification = "Fitness Lab";
        t26.experienceYears = 5;
        t26.specialization = "Strength";
        t26.personalTrainingFee = 5200;
        
        g26.showGymDetails();

        // g27
        Gym g27 = new Gym();
        g27.gymName = "Hardcore Fitness";
        g27.location = "Kammanahalli";
        g27.monthlyMembership = 2100;
        g27.hasSteamBath = false;
        g27.totalEquipmentCount = 75;
		
        Trainer t27 = new Trainer();
		g27.trainer = t27;
        t27.trainerName = "Rocky Bhai";
        t27.certification = "Experience Only";
        t27.experienceYears = 15;
        t27.specialization = "Mass Gain";
        t27.personalTrainingFee = 3000;
        
        g27.showGymDetails();

        // g28
        Gym g28 = new Gym();
        g28.gymName = "Revive Studio";
        g28.location = "Cooke Town";
        g28.monthlyMembership = 4800;
        g28.hasSteamBath = true;
        g28.totalEquipmentCount = 20;
		
        Trainer t28 = new Trainer();
		g28.trainer = t28;
        t28.trainerName = "Meera Seth";
        t28.certification = "Yoga Dip";
        t28.experienceYears = 8;
        t28.specialization = "Therapeutic Yoga";
        t28.personalTrainingFee = 7000;
        
        g28.showGymDetails();

        // g29
        Gym g29 = new Gym();
        g29.gymName = "Steel Gym";
        g29.location = "Peenya";
        g29.monthlyMembership = 1000;
        g29.hasSteamBath = false;
        g29.totalEquipmentCount = 100;
		
        Trainer t29 = new Trainer();
		g29.trainer = t29;
        t29.trainerName = "Bheem Singh";
        t29.certification = "Desi Akhada";
        t29.experienceYears = 30;
        t29.specialization = "Wrestling";
        t29.personalTrainingFee = 1000;
        
        g29.showGymDetails();
    }
}