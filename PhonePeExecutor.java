class PhonePeExecutor {
    public static void main(String[] args) {
        // p1
        PhonePe p1 = new PhonePe();
        p1.userName = "Akash Kumar";
        p1.phoneNumber = 9988776655L;
        p1.bankAccountLinked = "SBI";
        p1.walletBalance = 500.50;
        History h1 = new History();
        h1.transactionId = "TXN001";
        h1.receiverName = "Zomato";
        h1.amount = 350.00;
        h1.status = "Success";
        h1.date = "2023-10-01";
        p1.history = h1;
        p1.showAppDetails();

        // p2
        PhonePe p2 = new PhonePe();
        p2.userName = "Sagarika Sen";
        p2.phoneNumber = 8877665544L;
        p2.bankAccountLinked = "HDFC";
        p2.walletBalance = 1200.00;
        History h2 = new History();
        h2.transactionId = "TXN002";
        h2.receiverName = "Airtel Bill";
        h2.amount = 799.00;
        h2.status = "Success";
        h2.date = "2023-10-02";
        p2.history = h2;
        p2.showAppDetails();

        // p3
        PhonePe p3 = new PhonePe();
        p3.userName = "Vijay Mallya";
        p3.phoneNumber = 7766554433L;
        p3.bankAccountLinked = "ICICI";
        p3.walletBalance = 50.25;
        History h3 = new History();
        h3.transactionId = "TXN003";
        h3.receiverName = "Kingfisher Spirits";
        h3.amount = 5000.00;
        h3.status = "Failed";
        h3.date = "2023-10-03";
        p3.history = h3;
        p3.showAppDetails();

        // p4
        PhonePe p4 = new PhonePe();
        p4.userName = "Deepika Padukone";
        p4.phoneNumber = 6655443322L;
        p4.bankAccountLinked = "Axis Bank";
        p4.walletBalance = 15000.00;
        History h4 = new History();
        h4.transactionId = "TXN004";
        h4.receiverName = "Nykaa";
        h4.amount = 2500.00;
        h4.status = "Success";
        h4.date = "2023-10-04";
        p4.history = h4;
        p4.showAppDetails();

        // p5
        PhonePe p5 = new PhonePe();
        p5.userName = "Ranveer Singh";
        p5.phoneNumber = 5544332211L;
        p5.bankAccountLinked = "Kotak";
        p5.walletBalance = 800.00;
        History h5 = new History();
        h5.transactionId = "TXN005";
        h5.receiverName = "Adidas Store";
        h5.amount = 4500.00;
        h5.status = "Pending";
        h5.date = "2023-10-05";
        p5.history = h5;
        p5.showAppDetails();

        // p6
        PhonePe p6 = new PhonePe();
        p6.userName = "Alia Bhatt";
        p6.phoneNumber = 9911223344L;
        p6.bankAccountLinked = "Canara Bank";
        p6.walletBalance = 3200.00;
        History h6 = new History();
        h6.transactionId = "TXN006";
        h6.receiverName = "FirstCry";
        h6.amount = 1200.00;
        h6.status = "Success";
        h6.date = "2023-10-06";
        p6.history = h6;
        p6.showAppDetails();

        // p7
        PhonePe p7 = new PhonePe();
        p7.userName = "Virat Kohli";
        p7.phoneNumber = 8822334455L;
        p7.bankAccountLinked = "Yes Bank";
        p7.walletBalance = 9000.00;
        History h7 = new History();
        h7.transactionId = "TXN007";
        h7.receiverName = "Puma India";
        h7.amount = 8500.00;
        h7.status = "Success";
        h7.date = "2023-10-07";
        p7.history = h7;
        p7.showAppDetails();

        // p8
        PhonePe p8 = new PhonePe();
        p8.userName = "MS Dhoni";
        p8.phoneNumber = 7733445566L;
        p8.bankAccountLinked = "Bank of Baroda";
        p8.walletBalance = 100.00;
        History h8 = new History();
        h8.transactionId = "TXN008";
        h8.receiverName = "Organic Farms";
        h8.amount = 2000.00;
        h8.status = "Success";
        h8.date = "2023-10-08";
        p8.history = h8;
        p8.showAppDetails();

        // p9
        PhonePe p9 = new PhonePe();
        p9.userName = "Rishabh Pant";
        p9.phoneNumber = 6644556677L;
        p9.bankAccountLinked = "Union Bank";
        p9.walletBalance = 450.75;
        History h9 = new History();
        h9.transactionId = "TXN009";
        h9.receiverName = "Max Hospital";
        h9.amount = 15000.00;
        h9.status = "Success";
        h9.date = "2023-10-09";
        p9.history = h9;
        p9.showAppDetails();

        // p10
        PhonePe p10 = new PhonePe();
        p10.userName = "Hardik Pandya";
        p10.phoneNumber = 5566778899L;
        p10.bankAccountLinked = "IndusInd";
        p10.walletBalance = 6700.00;
        History h10 = new History();
        h10.transactionId = "TXN010";
        h10.receiverName = "Rolex Service";
        h10.amount = 25000.00;
        h10.status = "Failed";
        h10.date = "2023-10-10";
        p10.history = h10;
        p10.showAppDetails();
		
		// p11
        PhonePe p11 = new PhonePe();
        p11.userName = "Sunil Chhetri";
        p11.phoneNumber = 9812345678L;
        p11.bankAccountLinked = "Federal Bank";
        p11.walletBalance = 4200.00;
        History h11 = new History();
        h11.transactionId = "TXN011";
        h11.receiverName = "Nike India";
        h11.amount = 5500.00;
        h11.status = "Success";
        h11.date = "2023-11-11";
        p11.history = h11;
        p11.showAppDetails();

        // p12
        PhonePe p12 = new PhonePe();
        p12.userName = "Mary Kom";
        p12.phoneNumber = 9823456781L;
        p12.bankAccountLinked = "Canara Bank";
        p12.walletBalance = 1500.50;
        History h12 = new History();
        h12.transactionId = "TXN012";
        h12.receiverName = "Sports Academy";
        h12.amount = 3000.00;
        h12.status = "Success";
        h12.date = "2023-11-12";
        p12.history = h12;
        p12.showAppDetails();

        // p13
        PhonePe p13 = new PhonePe();
        p13.userName = "Neeraj Chopra";
        p13.phoneNumber = 9834567812L;
        p13.bankAccountLinked = "SBI";
        p13.walletBalance = 8000.00;
        History h13 = new History();
        h13.transactionId = "TXN013";
        h13.receiverName = "Gym Equip";
        h13.amount = 12000.00;
        h13.status = "Pending";
        h13.date = "2023-11-13";
        p13.history = h13;
        p13.showAppDetails();

        // p14
        PhonePe p14 = new PhonePe();
        p14.userName = "P.V. Sindhu";
        p14.phoneNumber = 9845678123L;
        p14.bankAccountLinked = "HDFC";
        p14.walletBalance = 2500.00;
        History h14 = new History();
        h14.transactionId = "TXN014";
        h14.receiverName = "Li-Ning Store";
        h14.amount = 450.00;
        h14.status = "Success";
        h14.date = "2023-11-14";
        p14.history = h14;
        p14.showAppDetails();

        // p15
        PhonePe p15 = new PhonePe();
        p15.userName = "Shah Rukh Khan";
        p15.phoneNumber = 9856781234L;
        p15.bankAccountLinked = "Axis Bank";
        p15.walletBalance = 99000.00;
        History h15 = new History();
        h15.transactionId = "TXN015";
        h15.receiverName = "Red Chillies";
        h15.amount = 50000.00;
        h15.status = "Success";
        h15.date = "2023-11-15";
        p15.history = h15;
        p15.showAppDetails();

        // p16
        PhonePe p16 = new PhonePe();
        p16.userName = "Arijit Singh";
        p16.phoneNumber = 9867812345L;
        p16.bankAccountLinked = "ICICI";
        p16.walletBalance = 3400.00;
        History h16 = new History();
        h16.transactionId = "TXN016";
        h16.receiverName = "Music Studio";
        h16.amount = 1500.00;
        h16.status = "Success";
        h16.date = "2023-11-16";
        p16.history = h16;
        p16.showAppDetails();

        // p17
        PhonePe p17 = new PhonePe();
        p17.userName = "Rashmika Mandanna";
        p17.phoneNumber = 9878123456L;
        p17.bankAccountLinked = "Kotak";
        p17.walletBalance = 6000.00;
        History h17 = new History();
        h17.transactionId = "TXN017";
        h17.receiverName = "Starbucks";
        h17.amount = 850.00;
        h17.status = "Success";
        h17.date = "2023-11-17";
        p17.history = h17;
        p17.showAppDetails();

        // p18
        PhonePe p18 = new PhonePe();
        p18.userName = "Allu Arjun";
        p18.phoneNumber = 9889123456L;
        p18.bankAccountLinked = "Yes Bank";
        p18.walletBalance = 12000.00;
        History h18 = new History();
        h18.transactionId = "TXN018";
        h18.receiverName = "Dance Studio";
        h18.amount = 2000.00;
        h18.status = "Failed";
        h18.date = "2023-11-18";
        p18.history = h18;
        p18.showAppDetails();

        // p19
        PhonePe p19 = new PhonePe();
        p19.userName = "Sachin Tendulkar";
        p19.phoneNumber = 9890123456L;
        p19.bankAccountLinked = "DBS Bank";
        p19.walletBalance = 10000.00;
        History h19 = new History();
        h19.transactionId = "TXN019";
        h19.receiverName = "MRF Tyres";
        h19.amount = 4000.00;
        h19.status = "Success";
        h19.date = "2023-11-19";
        p19.history = h19;
        p19.showAppDetails();

        // p20
        PhonePe p20 = new PhonePe();
        p20.userName = "Ratan Tata";
        p20.phoneNumber = 9901234567L;
        p20.bankAccountLinked = "Union Bank";
        p20.walletBalance = 50000.00;
        History h20 = new History();
        h20.transactionId = "TXN020";
        h20.receiverName = "Tata Trust";
        h20.amount = 10000.00;
        h20.status = "Success";
        h20.date = "2023-11-20";
        p20.history = h20;
        p20.showAppDetails();

        // p21
        PhonePe p21 = new PhonePe();
        p21.userName = "Elon Musk";
        p21.phoneNumber = 9912345670L;
        p21.bankAccountLinked = "DBS";
        p21.walletBalance = 9999.99;
        History h21 = new History();
        h21.transactionId = "TXN021";
        h21.receiverName = "SpaceX Lab";
        h21.amount = 25000.00;
        h21.status = "Failed";
        h21.date = "2023-11-21";
        p21.history = h21;
        p21.showAppDetails();

        // p22
        PhonePe p22 = new PhonePe();
        p22.userName = "Gautam Adani";
        p22.phoneNumber = 9923456701L;
        p22.bankAccountLinked = "Bank of Baroda";
        p22.walletBalance = 7500.00;
        History h22 = new History();
        h22.transactionId = "TXN022";
        h22.receiverName = "Port Logistics";
        h22.amount = 9000.00;
        h22.status = "Success";
        h22.date = "2023-11-22";
        p22.history = h22;
        p22.showAppDetails();

        // p23
        PhonePe p23 = new PhonePe();
        p23.userName = "Mukesh Ambani";
        p23.phoneNumber = 9934567012L;
        p23.bankAccountLinked = "RBL Bank";
        p23.walletBalance = 88000.00;
        History h23 = new History();
        h23.transactionId = "TXN023";
        h23.receiverName = "Jio Mart";
        h23.amount = 12000.00;
        h23.status = "Success";
        h23.date = "2023-11-23";
        p23.history = h23;
        p23.showAppDetails();

        // p24
        PhonePe p24 = new PhonePe();
        p24.userName = "Smriti Mandhana";
        p24.phoneNumber = 9945670123L;
        p24.bankAccountLinked = "Bandhan Bank";
        p24.walletBalance = 3200.00;
        History h24 = new History();
        h24.transactionId = "TXN024";
        h24.receiverName = "Bat Refurbish";
        h24.amount = 1500.00;
        h24.status = "Success";
        h24.date = "2023-11-24";
        p24.history = h24;
        p24.showAppDetails();

        // p25
        PhonePe p25 = new PhonePe();
        p25.userName = "Kapil Sharma";
        p25.phoneNumber = 9956701234L;
        p25.bankAccountLinked = "IDFC First";
        p25.walletBalance = 4100.00;
        History h25 = new History();
        h25.transactionId = "TXN025";
        h25.receiverName = "Netflix Sub";
        h25.amount = 649.00;
        h25.status = "Success";
        h25.date = "2023-11-25";
        p25.history = h25;
        p25.showAppDetails();

        // p26
        PhonePe p26 = new PhonePe();
        p26.userName = "Narendra Modi";
        p26.phoneNumber = 9967012345L;
        p26.bankAccountLinked = "SBI";
        p26.walletBalance = 100.00;
        History h26 = new History();
        h26.transactionId = "TXN026";
        h26.receiverName = "PM Cares";
        h26.amount = 5000.00;
        h26.status = "Success";
        h26.date = "2023-11-26";
        p26.history = h26;
        p26.showAppDetails();

        // p27
        PhonePe p27 = new PhonePe();
        p27.userName = "Kiara Advani";
        p27.phoneNumber = 9978123012L;
        p27.bankAccountLinked = "HDFC";
        p27.walletBalance = 5400.00;
        History h27 = new History();
        h27.transactionId = "TXN027";
        h27.receiverName = "Myntra";
        h27.amount = 3200.00;
        h27.status = "Success";
        h27.date = "2023-11-27";
        p27.history = h27;
        p27.showAppDetails();

        // p28
        PhonePe p28 = new PhonePe();
        p28.userName = "Kartik Aaryan";
        p28.phoneNumber = 9989123012L;
        p28.bankAccountLinked = "ICICI";
        p28.walletBalance = 2100.00;
        History h28 = new History();
        h28.transactionId = "TXN028";
        h28.receiverName = "PVR Cinemas";
        h28.amount = 1200.00;
        h28.status = "Pending";
        h28.date = "2023-11-28";
        p28.history = h28;
        p28.showAppDetails();

        // p29
        PhonePe p29 = new PhonePe();
        p29.userName = "Sara Ali Khan";
        p29.phoneNumber = 9990123012L;
        p29.bankAccountLinked = "Axis";
        p29.walletBalance = 1300.00;
        History h29 = new History();
        h29.transactionId = "TXN029";
        h29.receiverName = "Organic Salads";
        h29.amount = 950.00;
        h29.status = "Success";
        h29.date = "2023-11-29";
        p29.history = h29;
        p29.showAppDetails();
		
    }
}