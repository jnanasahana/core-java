class WeatherRunnerTwo {

    public static void main(String[] args) {

        Climate c = new Climate();
        c.climateType = "Dry";
        c.averageTemperature = 32;

        // Using constructor
        Weather w = new Weather(3, "Delhi", "Sunny", c);

        w.getWeatherDetails();
    }
}