class Salon {

    String services[] = new String[7];
    int index;

    public boolean addservices(String service) {

        boolean isAdded = false;

        if (index < services.length) {

            if (service != null && !service.isEmpty()) {
                services[index++] = service;
                isAdded = true;
            } else {
                System.out.println("Service is invalid");
            }

        } else {
            System.out.println("Salon is full...");
        }

        return isAdded;
    }

    public void getSalonDetails() {
        for (String service : services) {
            System.out.println(service);
        }
    }
}