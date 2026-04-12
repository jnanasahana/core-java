class Weather {

    int weatherId;
    String location;
    String weatherType;
    Climate climate;

    Weather() {
    }

    Weather(int weatherId, String location, String weatherType, Climate climate) {
        this.weatherId = weatherId;
        this.location = location;
        this.weatherType = weatherType;
        this.climate = climate;
    }

    public void getWeatherDetails() {
        System.out.println("Weather Id is: " + weatherId);
        System.out.println("Location is: " + location);
        System.out.println("Weather Type is: " + weatherType);

        // No if condition
        climate.getClimateDetails();
    }

    public boolean createClimate(Climate climate) {
        this.climate = climate;
        return true;
    }
}