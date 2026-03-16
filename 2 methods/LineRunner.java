class LineRunner{
	public static void main(String[] args){
		Line line = new Line();
		line.login("Jnana", "mypassword123");
		line.login(9876543210L);
	}
}