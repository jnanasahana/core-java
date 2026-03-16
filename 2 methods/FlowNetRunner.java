class FlowNetRunner {

    public static void main(String[] args){

        FlowNet flowNet = new FlowNet();
        flowNet.login("sanu", "12345");
        flowNet.login(9876543210L);

    }

}