class RailwayExecutor {
    public static void main(String[] args) {
        // rs1
        RailwayStation rs1 = new RailwayStation();
        rs1.stationName = "Krantivira Sangolli Rayanna";
        rs1.stationCode = "SBC";
        rs1.city = "Bengaluru";
        rs1.totalPlatforms = 10;
        Platform p1 = new Platform();
        p1.platformNumber = 1;
        p1.platformType = "Main";
        p1.hasEscalator = true;
        p1.currentTrainName = "Shatabdi Express";
        p1.arrivalTime = "06:00 AM";
        rs1.platform = p1;
        rs1.showStationDetails();

        // rs2
        RailwayStation rs2 = new RailwayStation();
        rs2.stationName = "Chhatrapati Shivaji Maharaj Terminus";
        rs2.stationCode = "CSMT";
        rs2.city = "Mumbai";
        rs2.totalPlatforms = 18;
        Platform p2 = new Platform();
        p2.platformNumber = 7;
        p2.platformType = "Terminal";
        p2.hasEscalator = true;
        p2.currentTrainName = "Deccan Queen";
        p2.arrivalTime = "05:15 PM";
        rs2.platform = p2;
        rs2.showStationDetails();

        // rs3
        RailwayStation rs3 = new RailwayStation();
        rs3.stationName = "Howrah Junction";
        rs3.stationCode = "HWH";
        rs3.city = "Kolkata";
        rs3.totalPlatforms = 23;
        Platform p3 = new Platform();
        p3.platformNumber = 22;
        p3.platformType = "Terminal";
        p3.hasEscalator = false;
        p3.currentTrainName = "Rajdhani Express";
        p3.arrivalTime = "10:50 AM";
        rs3.platform = p3;
        rs3.showStationDetails();

        // rs4
        RailwayStation rs4 = new RailwayStation();
        rs4.stationName = "New Delhi Railway Station";
        rs4.stationCode = "NDLS";
        rs4.city = "Delhi";
        rs4.totalPlatforms = 16;
        Platform p4 = new Platform();
        p4.platformNumber = 4;
        p4.platformType = "Main";
        p4.hasEscalator = true;
        p4.currentTrainName = "Vande Bharat";
        p4.arrivalTime = "08:20 AM";
        rs4.platform = p4;
        rs4.showStationDetails();

        // rs5
        RailwayStation rs5 = new RailwayStation();
        rs5.stationName = "Chennai Central";
        rs5.stationCode = "MAS";
        rs5.city = "Chennai";
        rs5.totalPlatforms = 17;
        Platform p5 = new Platform();
        p5.platformNumber = 11;
        p5.platformType = "Main";
        p5.hasEscalator = true;
        p5.currentTrainName = "Coromandel Express";
        p5.arrivalTime = "09:30 AM";
        rs5.platform = p5;
        rs5.showStationDetails();

        // rs6
        RailwayStation rs6 = new RailwayStation();
        rs6.stationName = "Secunderabad Junction";
        rs6.stationCode = "SC";
        rs6.city = "Hyderabad";
        rs6.totalPlatforms = 10;
        Platform p6 = new Platform();
        p6.platformNumber = 3;
        p6.platformType = "Main";
        p6.hasEscalator = true;
        p6.currentTrainName = "Faluknuma Express";
        p6.arrivalTime = "04:45 PM";
        rs6.platform = p6;
        rs6.showStationDetails();

        // rs7
        RailwayStation rs7 = new RailwayStation();
        rs7.stationName = "Ahmedabad Junction";
        rs7.stationCode = "ADI";
        rs7.city = "Ahmedabad";
        rs7.totalPlatforms = 12;
        Platform p7 = new Platform();
        p7.platformNumber = 1;
        p7.platformType = "Loop";
        p7.hasEscalator = true;
        p7.currentTrainName = "Karnavati Express";
        p7.arrivalTime = "02:10 PM";
        rs7.platform = p7;
        rs7.showStationDetails();

        // rs8
        RailwayStation rs8 = new RailwayStation();
        rs8.stationName = "Pune Junction";
        rs8.stationCode = "PUNE";
        rs8.city = "Pune";
        rs8.totalPlatforms = 6;
        Platform p8 = new Platform();
        p8.platformNumber = 6;
        p8.platformType = "Terminal";
        p8.hasEscalator = false;
        p8.currentTrainName = "Sinhagad Express";
        p8.arrivalTime = "06:05 AM";
        rs8.platform = p8;
        rs8.showStationDetails();

        // rs9
        RailwayStation rs9 = new RailwayStation();
        rs9.stationName = "Jaipur Junction";
        rs9.stationCode = "JP";
        rs9.city = "Jaipur";
        rs9.totalPlatforms = 7;
        Platform p9 = new Platform();
        p9.platformNumber = 2;
        p9.platformType = "Main";
        p9.hasEscalator = true;
        p9.currentTrainName = "Double Decker";
        p9.arrivalTime = "07:00 AM";
        rs9.platform = p9;
        rs9.showStationDetails();

        // rs10
        RailwayStation rs10 = new RailwayStation();
        rs10.stationName = "Lucknow Charbagh";
        rs10.stationCode = "LKO";
        rs10.city = "Lucknow";
        rs10.totalPlatforms = 9;
        Platform p10 = new Platform();
        p10.platformNumber = 5;
        p10.platformType = "Main";
        p10.hasEscalator = true;
        p10.currentTrainName = "Gomti Express";
        p10.arrivalTime = "05:45 AM";
        rs10.platform = p10;
        rs10.showStationDetails();
		
		// rs11
        RailwayStation rs11 = new RailwayStation();
        rs11.stationName = "Visakhapatnam Junction";
        rs11.stationCode = "VSKP";
        rs11.city = "Visakhapatnam";
        rs11.totalPlatforms = 8;
        Platform p11 = new Platform();
        p11.platformNumber = 1;
        p11.platformType = "Terminal";
        p11.hasEscalator = true;
        p11.currentTrainName = "Janmabhoomi Express";
        p11.arrivalTime = "06:15 AM";
        rs11.platform = p11;
        rs11.showStationDetails();

        // rs12
        RailwayStation rs12 = new RailwayStation();
        rs12.stationName = "Patna Junction";
        rs12.stationCode = "PNBE";
        rs12.city = "Patna";
        rs12.totalPlatforms = 10;
        Platform p12 = new Platform();
        p12.platformNumber = 3;
        p12.platformType = "Main";
        p12.hasEscalator = true;
        p12.currentTrainName = "Ganga Kaveri Express";
        p12.arrivalTime = "05:40 PM";
        rs12.platform = p12;
        rs12.showStationDetails();

        // rs13
        RailwayStation rs13 = new RailwayStation();
        rs13.stationName = "Vijayawada Junction";
        rs13.stationCode = "BZA";
        rs13.city = "Vijayawada";
        rs13.totalPlatforms = 10;
        Platform p13 = new Platform();
        p13.platformNumber = 10;
        p13.platformType = "Loop";
        p13.hasEscalator = true;
        p13.currentTrainName = "Pinakini Express";
        p13.arrivalTime = "06:10 AM";
        rs13.platform = p13;
        rs13.showStationDetails();

        // rs14
        RailwayStation rs14 = new RailwayStation();
        rs14.stationName = "Trivandrum Central";
        rs14.stationCode = "TVC";
        rs14.city = "Thiruvananthapuram";
        rs14.totalPlatforms = 5;
        Platform p14 = new Platform();
        p14.platformNumber = 1;
        p14.platformType = "Terminal";
        p14.hasEscalator = false;
        p14.currentTrainName = "Kerala Express";
        p14.arrivalTime = "11:15 AM";
        rs14.platform = p14;
        rs14.showStationDetails();

        // rs15
        RailwayStation rs15 = new RailwayStation();
        rs15.stationName = "Bhopal Junction";
        rs15.stationCode = "BPL";
        rs15.city = "Bhopal";
        rs15.totalPlatforms = 6;
        Platform p15 = new Platform();
        p15.platformNumber = 2;
        p15.platformType = "Main";
        p15.hasEscalator = true;
        p15.currentTrainName = "Bhopal Express";
        p15.arrivalTime = "09:00 PM";
        rs15.platform = p15;
        rs15.showStationDetails();

        // rs16
        RailwayStation rs16 = new RailwayStation();
        rs16.stationName = "Guwahati Railway Station";
        rs16.stationCode = "GHY";
        rs16.city = "Guwahati";
        rs16.totalPlatforms = 7;
        Platform p16 = new Platform();
        p16.platformNumber = 7;
        p16.platformType = "Terminal";
        p16.hasEscalator = true;
        p16.currentTrainName = "Saraighat Express";
        p16.arrivalTime = "12:30 PM";
        rs16.platform = p16;
        rs16.showStationDetails();

        // rs17
        RailwayStation rs17 = new RailwayStation();
        rs17.stationName = "Chandigarh Junction";
        rs17.stationCode = "CDG";
        rs17.city = "Chandigarh";
        rs17.totalPlatforms = 6;
        Platform p17 = new Platform();
        p17.platformNumber = 1;
        p17.platformType = "Terminal";
        p17.hasEscalator = true;
        p17.currentTrainName = "Paschim Express";
        p17.arrivalTime = "10:20 PM";
        rs17.platform = p17;
        rs17.showStationDetails();

        // rs18
        RailwayStation rs18 = new RailwayStation();
        rs18.stationName = "Amritsar Junction";
        rs18.stationCode = "ASR";
        rs18.city = "Amritsar";
        rs18.totalPlatforms = 7;
        Platform p18 = new Platform();
        p18.platformNumber = 1;
        p18.platformType = "Terminal";
        p18.hasEscalator = true;
        p18.currentTrainName = "Golden Temple Mail";
        p18.arrivalTime = "06:00 PM";
        rs18.platform = p18;
        rs18.showStationDetails();

        // rs19
        RailwayStation rs19 = new RailwayStation();
        rs19.stationName = "Varanasi Junction";
        rs19.stationCode = "BSB";
        rs19.city = "Varanasi";
        rs19.totalPlatforms = 9;
        Platform p19 = new Platform();
        p19.platformNumber = 9;
        p19.platformType = "Main";
        p19.hasEscalator = false;
        p19.currentTrainName = "Shiv Ganga Express";
        p19.arrivalTime = "07:30 PM";
        rs19.platform = p19;
        rs19.showStationDetails();

        // rs20
        RailwayStation rs20 = new RailwayStation();
        rs20.stationName = "Nagpur Junction";
        rs20.stationCode = "NGP";
        rs20.city = "Nagpur";
        rs20.totalPlatforms = 8;
        Platform p20 = new Platform();
        p20.platformNumber = 3;
        p20.platformType = "Loop";
        p20.hasEscalator = true;
        p20.currentTrainName = "Sewagram Express";
        p20.arrivalTime = "08:45 AM";
        rs20.platform = p20;
        rs20.showStationDetails();

        // rs21
        RailwayStation rs21 = new RailwayStation();
        rs21.stationName = "Coimbatore Junction";
        rs21.stationCode = "CBE";
        rs21.city = "Coimbatore";
        rs21.totalPlatforms = 6;
        Platform p21 = new Platform();
        p21.platformNumber = 4;
        p21.platformType = "Main";
        p21.hasEscalator = true;
        p21.currentTrainName = "Cheran Express";
        p21.arrivalTime = "10:10 PM";
        rs21.platform = p21;
        rs21.showStationDetails();

        // rs22
        RailwayStation rs22 = new RailwayStation();
        rs22.stationName = "Agra Cantt";
        rs22.stationCode = "AGC";
        rs22.city = "Agra";
        rs22.totalPlatforms = 6;
        Platform p22 = new Platform();
        p22.platformNumber = 1;
        p22.platformType = "Main";
        p22.hasEscalator = true;
        p22.currentTrainName = "Gatimaan Express";
        p22.arrivalTime = "09:50 AM";
        rs22.platform = p22;
        rs22.showStationDetails();

        // rs23
        RailwayStation rs23 = new RailwayStation();
        rs23.stationName = "Mysuru Junction";
        rs23.stationCode = "MYS";
        rs23.city = "Mysuru";
        rs23.totalPlatforms = 6;
        Platform p23 = new Platform();
        p23.platformNumber = 1;
        p23.platformType = "Terminal";
        p23.hasEscalator = true;
        p23.currentTrainName = "Tipu Express";
        p23.arrivalTime = "11:30 AM";
        rs23.platform = p23;
        rs23.showStationDetails();

        // rs24
        RailwayStation rs24 = new RailwayStation();
        rs24.stationName = "Madurai Junction";
        rs24.stationCode = "MDU";
        rs24.city = "Madurai";
        rs24.totalPlatforms = 8;
        Platform p24 = new Platform();
        p24.platformNumber = 2;
        p24.platformType = "Main";
        p24.hasEscalator = true;
        p24.currentTrainName = "Pandian Express";
        p24.arrivalTime = "08:35 PM";
        rs24.platform = p24;
        rs24.showStationDetails();

        // rs25
        RailwayStation rs25 = new RailwayStation();
        rs25.stationName = "Jodhpur Junction";
        rs25.stationCode = "JU";
        rs25.city = "Jodhpur";
        rs25.totalPlatforms = 5;
        Platform p25 = new Platform();
        p25.platformNumber = 5;
        p25.platformType = "Terminal";
        p25.hasEscalator = false;
        p25.currentTrainName = "Mandore Express";
        p25.arrivalTime = "08:10 PM";
        rs25.platform = p25;
        rs25.showStationDetails();

        // rs26
        RailwayStation rs26 = new RailwayStation();
        rs26.stationName = "Mangaluru Central";
        rs26.stationCode = "MAQ";
        rs26.city = "Mangaluru";
        rs26.totalPlatforms = 4;
        Platform p26 = new Platform();
        p26.platformNumber = 1;
        p26.platformType = "Terminal";
        p26.hasEscalator = false;
        p26.currentTrainName = "Matsyagandha Express";
        p26.arrivalTime = "02:45 PM";
        rs26.platform = p26;
        rs26.showStationDetails();

        // rs27
        RailwayStation rs27 = new RailwayStation();
        rs27.stationName = "Ranchi Junction";
        rs27.stationCode = "RNC";
        rs27.city = "Ranchi";
        rs27.totalPlatforms = 5;
        Platform p27 = new Platform();
        p27.platformNumber = 3;
        p27.platformType = "Loop";
        p27.hasEscalator = true;
        p27.currentTrainName = "Hatya Express";
        p27.arrivalTime = "04:20 AM";
        rs27.platform = p27;
        rs27.showStationDetails();

        // rs28
        RailwayStation rs28 = new RailwayStation();
        rs28.stationName = "Dehradun Terminal";
        rs28.stationCode = "DDN";
        rs28.city = "Dehradun";
        rs28.totalPlatforms = 4;
        Platform p28 = new Platform();
        p28.platformNumber = 1;
        p28.platformType = "Terminal";
        p28.hasEscalator = false;
        p28.currentTrainName = "Mussoorie Express";
        p28.arrivalTime = "07:20 AM";
        rs28.platform = p28;
        rs28.showStationDetails();

        // rs29
        RailwayStation rs29 = new RailwayStation();
        rs29.stationName = "Shimla Railway Station";
        rs29.stationCode = "SML";
        rs29.city = "Shimla";
        rs29.totalPlatforms = 2;
        Platform p29 = new Platform();
        p29.platformNumber = 2;
        p29.platformType = "Terminal";
        p29.hasEscalator = false;
        p29.currentTrainName = "Himalayan Queen";
        p29.arrivalTime = "10:40 AM";
        rs29.platform = p29;
        rs29.showStationDetails();
		
    }
}