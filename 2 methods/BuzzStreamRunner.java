class BuzzStreamRunner{
	
	public static void main(String[] args) {

        BuzzStream buzzStream = new BuzzStream();
        buzzStream.login("sanu", "12345");
        buzzStream.login(9876543210L);

    }
	
}