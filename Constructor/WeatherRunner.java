class WeatherRunner {

    public static void main(String[] args) {

        Weather w = new Weather();
        w.weatherId = 1;
        w.location = "Bangalore";
        w.weatherType = "Rainy";

        Climate c = new Climate();
        c.climateType = "Tropical";
        c.averageTemperature = 28;

        // Direct reference
        w.climate = c;

        w.getWeatherDetails();
    }
}