class WeatherRunnerOne {

    public static void main(String[] args) {

        Weather w = new Weather();
        w.weatherId = 2;
        w.location = "Mysore";
        w.weatherType = "Cloudy";

        Climate c = new Climate();
        c.climateType = "Moderate";
        c.averageTemperature = 25;

        // Using method
        w.createClimate(c);

        w.getWeatherDetails();
    }
}