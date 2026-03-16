class Restaurant {
	
    static boolean tableOccupied = false;

    static void occupyTable() {
        if (tableOccupied == false) {
            tableOccupied = true;
            System.out.println("Customer occupied the table");
        } else {
            System.out.println("Table already booked");
        }
    }
	
	static void waiterCome() {
        if (tableOccupied) {
            System.out.println("Waiter came to the table");
        } else {
            System.out.println("No customer at the table");
        }
    }
	
	static void decidefood(){
		if(tableOccupied == true){
			System.out.println("----Menu---");
			System.out.println("1. Palavo");
			System.out.println("2. Malasa Dosa");
			System.out.println("3. Idli Samdar");
			System.out.println("4. malasa rice");
		}else{
			System.out.println("Food is not available. Cannot show a menu");
		}
	}
	
	static void takeOrder(String item) {
        if (tableOccupied) {
            System.out.println("Waiter took order: " + item);
        } else {
            System.out.println("No customer to take order");
        }
    }
}