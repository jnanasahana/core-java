class DigitalZoneExecutor {
    
    public static void main(String[] args){
        
        DigitalZone ref = new DigitalZone();
        
        boolean added = ref.addlaptopBrandNames("Dell");
        System.out.println(added);
        
        added = ref.addlaptopBrandNames("HP");
        System.out.println(added);
        
        added = ref.addlaptopBrandNames("Lenovo");
        System.out.println(added);
        
        added = ref.addlaptopBrandNames("Asus");
        System.out.println(added);
        
        added = ref.addlaptopBrandNames("Acer");
        System.out.println(added);
        
        added = ref.addlaptopBrandNames("Apple");
        System.out.println(added);

        added = ref.addlaptopBrandNames("MSI");
        System.out.println(added);
        
        ref.getDigitalZoneDetails();
        
    }
}