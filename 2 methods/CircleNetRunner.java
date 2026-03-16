class CircleNetRunner{
	public static void main(String[] args){

        CircleNet circleNet = new CircleNet();

        circleNet.login("Jnana", "mypassword123");
        circleNet.login(9876543210L);

    }
}