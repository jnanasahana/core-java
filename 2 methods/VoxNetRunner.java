class VoxNetRunner{
	public static void main(String[] args){

        VoxNet voxNet = new VoxNet();

        voxNet.login("Jnana", "mypassword123");
        voxNet.login(9876543210L);
    }
}