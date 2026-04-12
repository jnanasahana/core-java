class BankExecutor {
    public static void main(String[] args) {

        // b1
        Bank b1 = new Bank();
        b1.bankName = "SBI";
        b1.branch = "Rajajinagar";
        b1.ifscCode = "SBIN0001";
        b1.interestRate = 3.5;
        AccountHolder h1 = new AccountHolder();
        b1.accountHolder = h1;
        h1.name = "Rahul Sharma";
        h1.adhaarNumber = 123456789012L;
        h1.address = "Indiranagar, Bangalore";
        h1.occupation = "Software Engineer";
        h1.isNri = false;
        b1.getBankDetails();

        // b2
        Bank b2 = new Bank();
        b2.bankName = "HDFC";
        b2.branch = "Koramangala";
        b2.ifscCode = "HDFC0002";
        b2.interestRate = 4.0;
        AccountHolder h2 = new AccountHolder();
        b2.accountHolder = h2;
        h2.name = "Priya Nair";
        h2.adhaarNumber = 987654321098L;
        h2.address = "Whitefield, Bangalore";
        h2.occupation = "Doctor";
        h2.isNri = true;
        b2.getBankDetails();

        // b3
        Bank b3 = new Bank();
        b3.bankName = "ICICI";
        b3.branch = "Jayanagar";
        b3.ifscCode = "ICIC0003";
        b3.interestRate = 3.8;
        AccountHolder h3 = new AccountHolder();
        b3.accountHolder = h3;
        h3.name = "Amit Patel";
        h3.adhaarNumber = 456789123456L;
        h3.address = "Hebbal, Bangalore";
        h3.occupation = "Architect";
        h3.isNri = false;
        b3.getBankDetails();

        // b4
        Bank b4 = new Bank();
        b4.bankName = "Axis Bank";
        b4.branch = "MG Road";
        b4.ifscCode = "UTIB0004";
        b4.interestRate = 3.9;
        AccountHolder h4 = new AccountHolder();
        b4.accountHolder = h4;
        h4.name = "Sneha Rao";
        h4.adhaarNumber = 112233445566L;
        h4.address = "Malleshwaram, Bangalore";
        h4.occupation = "Analyst";
        h4.isNri = false;
        b4.getBankDetails();

        // b5
        Bank b5 = new Bank();
        b5.bankName = "Canara Bank";
        b5.branch = "Electronic City";
        b5.ifscCode = "CNRB0005";
        b5.interestRate = 3.2;
        AccountHolder h5 = new AccountHolder();
        b5.accountHolder = h5;
        h5.name = "Vikram Seth";
        h5.adhaarNumber = 223344556677L;
        h5.address = "HSR Layout, Bangalore";
        h5.occupation = "Manager";
        h5.isNri = true;
        b5.getBankDetails();

        // b6
        Bank b6 = new Bank();
        b6.bankName = "Kotak Bank";
        b6.branch = "Bannerghatta";
        b6.ifscCode = "KKBK0006";
        b6.interestRate = 4.5;
        AccountHolder h6 = new AccountHolder();
        b6.accountHolder = h6;
        h6.name = "Ananya Das";
        h6.adhaarNumber = 334455667788L;
        h6.address = "JP Nagar, Bangalore";
        h6.occupation = "Teacher";
        h6.isNri = false;
        b6.getBankDetails();

        // b7
        Bank b7 = new Bank();
        b7.bankName = "Yes Bank";
        b7.branch = "Frazer Town";
        b7.ifscCode = "YESB0007";
        b7.interestRate = 4.2;
        AccountHolder h7 = new AccountHolder();
        b7.accountHolder = h7;
        h7.name = "Rohan Gupta";
        h7.adhaarNumber = 445566778899L;
        h7.address = "Cooke Town, Bangalore";
        h7.occupation = "Chef";
        h7.isNri = false;
        b7.getBankDetails();

        // b8
        Bank b8 = new Bank();
        b8.bankName = "Punjab National Bank";
        b8.branch = "Ulsoor";
        b8.ifscCode = "PUNB0008";
        b8.interestRate = 3.4;
        AccountHolder h8 = new AccountHolder();
        b8.accountHolder = h8;
        h8.name = "Meera Iyer";
        h8.adhaarNumber = 556677889900L;
        h8.address = "CV Raman Nagar, Bangalore";
        h8.occupation = "Scientist";
        h8.isNri = true;
        b8.getBankDetails();

        // b9
        Bank b9 = new Bank();
        b9.bankName = "Bank of Baroda";
        b9.branch = "Basavanagudi";
        b9.ifscCode = "BARB0009";
        b9.interestRate = 3.6;
        AccountHolder h9 = new AccountHolder();
        b9.accountHolder = h9;
        h9.name = "Suresh Raina";
        h9.adhaarNumber = 667788990011L;
        h9.address = "Banashankari, Bangalore";
        h9.occupation = "Cricketer";
        h9.isNri = false;
        b9.getBankDetails();

        // b10
        Bank b10 = new Bank();
        b10.bankName = "IDFC First";
        b10.branch = "Sadashivnagar";
        b10.ifscCode = "IDFB0010";
        b10.interestRate = 5.0;
        AccountHolder h10 = new AccountHolder();
        b10.accountHolder = h10;
        h10.name = "Kavita Reddy";
        h10.adhaarNumber = 778899001122L;
        h10.address = "Vasanth Nagar, Bangalore";
        h10.occupation = "Artist";
        h10.isNri = false;
        b10.getBankDetails();

        // b11
        Bank b11 = new Bank();
        b11.bankName = "Federal Bank";
        b11.branch = "Richards Town";
        b11.ifscCode = "FDRL0011";
        b11.interestRate = 3.7;
        AccountHolder h11 = new AccountHolder();
        b11.accountHolder = h11;
        h11.name = "Nitin Gadkari";
        h11.adhaarNumber = 889900112233L;
        h11.address = "Nagpur Colony, Bangalore";
        h11.occupation = "Contractor";
        h11.isNri = false;
        b11.getBankDetails();

        // b12
        Bank b12 = new Bank();
        b12.bankName = "Union Bank";
        b12.branch = "RT Nagar";
        b12.ifscCode = "UBIN0012";
        b12.interestRate = 3.3;
        AccountHolder h12 = new AccountHolder();
        b12.accountHolder = h12;
        h12.name = "Divya Spandana";
        h12.adhaarNumber = 990011223344L;
        h12.address = "Sanjaynagar, Bangalore";
        h12.occupation = "Designer";
        h12.isNri = true;
        b12.getBankDetails();

        // b13
        Bank b13 = new Bank();
        b13.bankName = "IndusInd Bank";
        b13.branch = "Lavelle Road";
        b13.ifscCode = "INDB0013";
        b13.interestRate = 4.8;
        AccountHolder h13 = new AccountHolder();
        b13.accountHolder = h13;
        h13.name = "Arjun Kapoor";
        h13.adhaarNumber = 101122334455L;
        h13.address = "Shantinagar, Bangalore";
        h13.occupation = "Pilot";
        h13.isNri = false;
        b13.getBankDetails();

        // b14
        Bank b14 = new Bank();
        b14.bankName = "Standard Chartered";
        b14.branch = "Church Street";
        b14.ifscCode = "SCBL0014";
        b14.interestRate = 3.1;
        AccountHolder h14 = new AccountHolder();
        b14.accountHolder = h14;
        h14.name = "Sanjana G";
        h14.adhaarNumber = 202233445566L;
        h14.address = "Benson Town, Bangalore";
        h14.occupation = "Lawyer";
        h14.isNri = false;
        b14.getBankDetails();

        // b15
        Bank b15 = new Bank();
        b15.bankName = "DBS Bank";
        b15.branch = "Outer Ring Road";
        b15.ifscCode = "DBSS0015";
        b15.interestRate = 4.1;
        AccountHolder h15 = new AccountHolder();
        b15.accountHolder = h15;
        h15.name = "Manish Pandey";
        h15.adhaarNumber = 303344556677L;
        h15.address = "Marathahalli, Bangalore";
        h15.occupation = "HR Manager";
        h15.isNri = true;
        b15.getBankDetails();

        // b16
        Bank b16 = new Bank();
        b16.bankName = "South Indian Bank";
        b16.branch = "Yelahanka";
        b16.ifscCode = "SIBL0016";
        b16.interestRate = 3.55;
        AccountHolder h16 = new AccountHolder();
        b16.accountHolder = h16;
        h16.name = "Lakshmi Menon";
        h16.adhaarNumber = 404455667788L;
        h16.address = "Sahakar Nagar, Bangalore";
        h16.occupation = "Physiotherapist";
        h16.isNri = false;
        b16.getBankDetails();

        // b17
        Bank b17 = new Bank();
        b17.bankName = "Karur Vysya Bank";
        b17.branch = "Peenya";
        b17.ifscCode = "KVBL0017";
        b17.interestRate = 3.95;
        AccountHolder h17 = new AccountHolder();
        b17.accountHolder = h17;
        h17.name = "Ganesh Hegde";
        h17.adhaarNumber = 505566778899L;
        h17.address = "Dasarahalli, Bangalore";
        h17.occupation = "Manufacturer";
        h17.isNri = false;
        b17.getBankDetails();

        // b18
        Bank b18 = new Bank();
        b18.bankName = "Bandhan Bank";
        b18.branch = "Kengeri";
        b18.ifscCode = "BDBL0018";
        b18.interestRate = 4.4;
        AccountHolder h18 = new AccountHolder();
        b18.accountHolder = h18;
        h18.name = "Pooja Hegde";
        h18.adhaarNumber = 606677889900L;
        h18.address = "Ullal, Bangalore";
        h18.occupation = "Student";
        h18.isNri = false;
        b18.getBankDetails();

        // b19
        Bank b19 = new Bank();
        b19.bankName = "Karnataka Bank";
        b19.branch = "Vijayanagar";
        b19.ifscCode = "KARB0019";
        b19.interestRate = 3.65;
        AccountHolder h19 = new AccountHolder();
        b19.accountHolder = h19;
        h19.name = "Shiva Rajkumar";
        h19.adhaarNumber = 707788990011L;
        h19.address = "Nagarbhavi, Bangalore";
        h19.occupation = "Actor";
        h19.isNri = false;
        b19.getBankDetails();

        // b20
        Bank b20 = new Bank();
        b20.bankName = "RBL Bank";
        b20.branch = "BTM Layout";
        b20.ifscCode = "RATN0020";
        b20.interestRate = 4.6;
        AccountHolder h20 = new AccountHolder();
        b20.accountHolder = h20;
        h20.name = "Zoya Akhtar";
        h20.adhaarNumber = 808899001122L;
        h20.address = "Madiwala, Bangalore";
        h20.occupation = "Writer";
        h20.isNri = true;
        b20.getBankDetails();
		
    }
}