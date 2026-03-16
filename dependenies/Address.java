class Address {
    static void info() {
        System.out.println("Address: Primary residence info found.");
        Street.details();
    }
}

class Street {
    static void details() {
        System.out.println("Street: 123 Java Lane.");
        pincode();
    }
    static void pincode() {
        System.out.println("Street: Pincode 560001.");
    }
}