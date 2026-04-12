class PersonExecutor {
    public static void main(String[] args) {
        
        // p1
        Person p1 = new Person();
        p1.name = "Jnana Jyothi"; p1.age = 21; p1.gender = "Female"; p1.bloodGroup = "O+"; p1.city = "Chikmagaluru";
        GovernmentIdentification id1 = new GovernmentIdentification(); id1.idType = "Aadhar"; id1.idNumber = "1234-5678-9012"; id1.issuedDate = "2015-05-10"; id1.issuingAuthority = "UIDAI";
        p1.idCard = id1; p1.showPersonDetails();

        // p2
        Person p2 = new Person();
        p2.name = "Rahul Dravid"; p2.age = 51; p2.gender = "Male"; p2.bloodGroup = "A+"; p2.city = "Bengaluru";
        GovernmentIdentification id2 = new GovernmentIdentification(); id2.idType = "Passport"; id2.idNumber = "Z1234567"; id2.issuedDate = "2020-01-15"; id2.expiryDate = "2030-01-14"; id2.issuingAuthority = "Ministry of External Affairs";
        p2.idCard = id2; p2.showPersonDetails();

        // p3
        Person p3 = new Person();
        p3.name = "Sneha Hegde"; p3.age = 28; p3.gender = "Female"; p3.bloodGroup = "B+"; p3.city = "Mysuru";
        GovernmentIdentification id3 = new GovernmentIdentification(); id3.idType = "PAN Card"; id3.idNumber = "ABCDE1234F"; id3.issuedDate = "2018-11-20"; id3.issuingAuthority = "Income Tax Dept";
        p3.idCard = id3; p3.showPersonDetails();

        // p4
        Person p4 = new Person();
        p4.name = "Vikram Rathore"; p4.age = 35; p4.gender = "Male"; p4.bloodGroup = "AB+"; p4.city = "Pune";
        GovernmentIdentification id4 = new GovernmentIdentification(); id4.idType = "Voter ID"; id4.idNumber = "VOT987654"; id4.issuedDate = "2014-03-05"; id4.issuingAuthority = "Election Commission";
        p4.idCard = id4; p4.showPersonDetails();

        // p5
        Person p5 = new Person();
        p5.name = "Priya Mani"; p5.age = 32; p5.gender = "Female"; p5.bloodGroup = "O-"; p5.city = "Chennai";
        GovernmentIdentification id5 = new GovernmentIdentification(); id5.idType = "Driving License"; id5.idNumber = "TN01 20120005"; id5.issuedDate = "2012-08-12"; id5.expiryDate = "2032-08-11"; id5.issuingAuthority = "RTO Chennai";
        p5.idCard = id5; p5.showPersonDetails();

        // p6
        Person p6 = new Person();
        p6.name = "Amitabh Bachchan"; p6.age = 81; p6.gender = "Male"; p6.bloodGroup = "B-"; p6.city = "Mumbai";
        GovernmentIdentification id6 = new GovernmentIdentification(); id6.idType = "Passport"; id6.idNumber = "M1122334"; id6.issuedDate = "2021-06-21"; id6.expiryDate = "2031-06-20"; id6.issuingAuthority = "MEA India";
        p6.idCard = id6; p6.showPersonDetails();

        // p7
        Person p7 = new Person();
        p7.name = "Kavita Reddy"; p7.age = 40; p7.gender = "Female"; p7.bloodGroup = "A-"; p7.city = "Hyderabad";
        GovernmentIdentification id7 = new GovernmentIdentification(); id7.idType = "Aadhar"; id7.idNumber = "9988-7766-5544"; id7.issuedDate = "2011-12-12"; id7.issuingAuthority = "UIDAI";
        p7.idCard = id7; p7.showPersonDetails();

        // p8
        Person p8 = new Person();
        p8.name = "Suresh Raina"; p8.age = 37; p8.gender = "Male"; p8.bloodGroup = "O+"; p8.city = "Ghaziabad";
        GovernmentIdentification id8 = new GovernmentIdentification(); id8.idType = "PAN Card"; id8.idNumber = "PLMKO9876Q"; id8.issuedDate = "2010-02-15"; id8.issuingAuthority = "IT Dept";
        p8.idCard = id8; p8.showPersonDetails();

        // p9
        Person p9 = new Person();
        p9.name = "Deepika Rai"; p9.age = 26; p9.gender = "Female"; p9.bloodGroup = "B+"; p9.city = "Mangaluru";
        GovernmentIdentification id9 = new GovernmentIdentification(); id9.idType = "Aadhar"; id9.idNumber = "5544-3322-1100"; id9.issuedDate = "2016-07-22"; id9.issuingAuthority = "UIDAI";
        p9.idCard = id9; p9.showPersonDetails();

        // p10
        Person p10 = new Person();
        p10.name = "Manish Pandey"; p10.age = 34; p10.gender = "Male"; p10.bloodGroup = "A+"; p10.city = "Nainital";
        GovernmentIdentification id10 = new GovernmentIdentification(); id10.idType = "Passport"; id10.idNumber = "P0099887"; id10.issuedDate = "2019-09-09"; id10.expiryDate = "2029-09-08"; id10.issuingAuthority = "MEA India";
        p10.idCard = id10; p10.showPersonDetails();

        // p11
        Person p11 = new Person();
        p11.name = "Rani Mukerji"; p11.age = 46; p11.gender = "Female"; p11.bloodGroup = "AB-"; p11.city = "Kolkata";
        GovernmentIdentification id11 = new GovernmentIdentification(); id11.idType = "Voter ID"; id11.idNumber = "WB7766554"; id11.issuedDate = "2000-01-01"; id11.issuingAuthority = "Election Commission";
        p11.idCard = id11; p11.showPersonDetails();

        // p12
        Person p12 = new Person();
        p12.name = "Mahendra Dhoni"; p12.age = 42; p12.gender = "Male"; p12.bloodGroup = "O+"; p12.city = "Ranchi";
        GovernmentIdentification id12 = new GovernmentIdentification(); id12.idType = "Aadhar"; id12.idNumber = "1111-2222-3333"; id12.issuedDate = "2012-05-05"; id12.issuingAuthority = "UIDAI";
        p12.idCard = id12; p12.showPersonDetails();

        // p13
        Person p13 = new Person();
        p13.name = "Alia Bhatt"; p13.age = 31; p13.gender = "Female"; p13.bloodGroup = "A+"; p13.city = "Mumbai";
        GovernmentIdentification id13 = new GovernmentIdentification(); id13.idType = "PAN Card"; id13.idNumber = "ALIA1234BH"; id13.issuedDate = "2013-04-10"; id13.issuingAuthority = "Income Tax Dept";
        p13.idCard = id13; p13.showPersonDetails();

        // p14
        Person p14 = new Person();
        p14.name = "Virat Kohli"; p14.age = 35; p14.gender = "Male"; p14.bloodGroup = "B+"; p14.city = "Delhi";
        GovernmentIdentification id14 = new GovernmentIdentification(); id14.idType = "Aadhar"; id14.idNumber = "1818-1818-1818"; id14.issuedDate = "2014-06-18"; id14.issuingAuthority = "UIDAI";
        p14.idCard = id14; p14.showPersonDetails();

        // p15
        Person p15 = new Person();
        p15.name = "Anushka Sharma"; p15.age = 35; p15.gender = "Female"; p15.bloodGroup = "AB+"; p15.city = "Ayodhya";
        GovernmentIdentification id15 = new GovernmentIdentification(); id15.idType = "Passport"; id15.idNumber = "AS554433"; id15.issuedDate = "2023-01-01"; id15.expiryDate = "2033-01-01"; id15.issuingAuthority = "MEA India";
        p15.idCard = id15; p15.showPersonDetails();

        // p16
        Person p16 = new Person();
        p16.name = "Sachin Tendulkar"; p16.age = 50; p16.gender = "Male"; p16.bloodGroup = "A+"; p16.city = "Mumbai";
        GovernmentIdentification id16 = new GovernmentIdentification(); id16.idType = "Aadhar"; id16.idNumber = "1001-1001-1001"; id16.issuedDate = "2011-10-10"; id16.issuingAuthority = "UIDAI";
        p16.idCard = id16; p16.showPersonDetails();

        // p17
        Person p17 = new Person();
        p17.name = "P.V. Sindhu"; p17.age = 28; p17.gender = "Female"; p17.bloodGroup = "O+"; p17.city = "Hyderabad";
        GovernmentIdentification id17 = new GovernmentIdentification(); id17.idType = "Driving License"; id17.idNumber = "TS09 20159988"; id17.issuedDate = "2015-02-28"; id17.expiryDate = "2035-02-27"; id17.issuingAuthority = "RTO Telangana";
        p17.idCard = id17; p17.showPersonDetails();

        // p18
        Person p18 = new Person();
        p18.name = "Rohit Sharma"; p18.age = 36; p18.gender = "Male"; p18.bloodGroup = "B+"; p18.city = "Nagpur";
        GovernmentIdentification id18 = new GovernmentIdentification(); id18.idType = "Voter ID"; id18.idNumber = "MH454545"; id18.issuedDate = "2008-04-30"; id18.issuingAuthority = "Election Commission";
        p18.idCard = id18; p18.showPersonDetails();

        // p19
        Person p19 = new Person();
        p19.name = "Mary Kom"; p19.age = 41; p19.gender = "Female"; p19.bloodGroup = "AB+"; p19.city = "Imphal";
        GovernmentIdentification id19 = new GovernmentIdentification(); id19.idType = "Aadhar"; id19.idNumber = "7777-8888-9999"; id19.issuedDate = "2013-11-24"; id19.issuingAuthority = "UIDAI";
        p19.idCard = id19; p19.showPersonDetails();

        // p20
        Person p20 = new Person();
        p20.name = "Sunil Chhetri"; p20.age = 39; p20.gender = "Male"; p20.bloodGroup = "O-"; p20.city = "Secunderabad";
        GovernmentIdentification id20 = new GovernmentIdentification(); id20.idType = "Passport"; id20.idNumber = "SC991100"; id20.issuedDate = "2022-03-03"; id20.expiryDate = "2032-03-02"; id20.issuingAuthority = "MEA India";
        p20.idCard = id20; p20.showPersonDetails();

        // p21
        Person p21 = new Person();
        p21.name = "Rashmika Mandanna"; p21.age = 27; p21.gender = "Female"; p21.bloodGroup = "A+"; p21.city = "Virajpet";
        GovernmentIdentification id21 = new GovernmentIdentification(); id21.idType = "Aadhar"; id21.idNumber = "1212-3434-5656"; id21.issuedDate = "2014-04-05"; id21.issuingAuthority = "UIDAI";
        p21.idCard = id21; p21.showPersonDetails();

        // p22
        Person p22 = new Person();
        p22.name = "Rishab Shetty"; p22.age = 40; p22.gender = "Male"; p22.bloodGroup = "B+"; p22.city = "Kundapura";
        GovernmentIdentification id22 = new GovernmentIdentification(); id22.idType = "PAN Card"; id22.idNumber = "RISHB7788K"; id22.issuedDate = "2015-08-08"; id22.issuingAuthority = "IT Dept";
        p22.idCard = id22; p22.showPersonDetails();

        // p23
        Person p23 = new Person();
        p23.name = "Samantha Ruth"; p23.age = 36; p23.gender = "Female"; p23.bloodGroup = "O+"; p23.city = "Chennai";
        GovernmentIdentification id23 = new GovernmentIdentification(); id23.idType = "Aadhar"; id23.idNumber = "9090-8080-7070"; id23.issuedDate = "2012-10-10"; id23.issuingAuthority = "UIDAI";
        p23.idCard = id23; p23.showPersonDetails();

        // p24
        Person p24 = new Person();
        p24.name = "Allu Arjun"; p24.age = 41; p24.gender = "Male"; p24.bloodGroup = "AB+"; p24.city = "Palakollu";
        GovernmentIdentification id24 = new GovernmentIdentification(); id24.idType = "Voter ID"; id24.idNumber = "AP00112233"; id24.issuedDate = "2002-04-08"; id24.issuingAuthority = "Election Commission";
        p24.idCard = id24; p24.showPersonDetails();

        // p25
        Person p25 = new Person();
        p25.name = "Kirti Suresh"; p25.age = 31; p25.gender = "Female"; p25.bloodGroup = "A-"; p25.city = "Trivandrum";
        GovernmentIdentification id25 = new GovernmentIdentification(); id25.idType = "Aadhar"; id25.idNumber = "6677-8899-0011"; id25.issuedDate = "2017-03-03"; id25.issuingAuthority = "UIDAI";
        p25.idCard = id25; p25.showPersonDetails();

        // p26
        Person p26 = new Person();
        p26.name = "Suriya Sivakumar"; p26.age = 48; p26.gender = "Male"; p26.bloodGroup = "O+"; p26.city = "Chennai";
        GovernmentIdentification id26 = new GovernmentIdentification(); id26.idType = "PAN Card"; id26.idNumber = "SURIA4433S"; id26.issuedDate = "2005-07-23"; id26.issuingAuthority = "IT Dept";
        p26.idCard = id26; p26.showPersonDetails();

        // p27
        Person p27 = new Person();
        p27.name = "Nayanthara"; p27.age = 39; p27.gender = "Female"; p27.bloodGroup = "B+"; p27.city = "Thiruvalla";
        GovernmentIdentification id27 = new GovernmentIdentification(); id27.idType = "Passport"; id27.idNumber = "N1239874"; id27.issuedDate = "2024-01-01"; id27.expiryDate = "2034-01-01"; id27.issuingAuthority = "MEA India";
        p27.idCard = id27; p27.showPersonDetails();

        // p28
        Person p28 = new Person();
        p28.name = "Vijay Sethupathi"; p28.age = 46; p28.gender = "Male"; p28.bloodGroup = "AB-"; p28.city = "Rajapalayam";
        GovernmentIdentification id28 = new GovernmentIdentification(); id28.idType = "Aadhar"; id28.idNumber = "4455-6677-8899"; id28.issuedDate = "2015-01-16"; id28.issuingAuthority = "UIDAI";
        p28.idCard = id28; p28.showPersonDetails();

        // p29
        Person p29 = new Person();
        p29.name = "Trisha Krishnan"; p29.age = 40; p29.gender = "Female"; p29.bloodGroup = "O+"; p29.city = "Chennai";
        GovernmentIdentification id29 = new GovernmentIdentification(); id29.idType = "Voter ID"; id29.idNumber = "TN00998877"; id29.issuedDate = "2001-05-04"; id29.issuingAuthority = "Election Commission";
        p29.idCard = id29; p29.showPersonDetails();
    }
}