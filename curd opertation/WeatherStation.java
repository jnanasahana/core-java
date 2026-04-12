class WeatherStation {

    String temperatureReadings[] = new String[17];
    int index;

    public boolean addtemperatureReadings(String temp) {

        boolean isAdded = false;

        if (index < temperatureReadings.length) {

            if (temp != null && !temp.isEmpty()) {
                temperatureReadings[index++] = temp;
                isAdded = true;
            } else {
                System.out.println("Temperature is invalid");
            }

        } else {
            System.out.println("WeatherStation is full...");
        }

        return isAdded;
    }

    public void getWeatherStationDetails() {
        for (String temp : temperatureReadings) {
            System.out.println(temp);
        }
    }
}