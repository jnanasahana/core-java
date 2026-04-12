class WeatherStationExecutor {

    public static void main(String[] args){

        WeatherStation ref = new WeatherStation();

        boolean added = ref.addtemperatureReadings("30°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("28°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("32°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("29°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("31°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("27°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("33°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("34°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("35°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("36°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("26°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("25°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("24°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("23°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("22°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("21°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("20°C");
        System.out.println(added);

        added = ref.addtemperatureReadings("19°C");
        System.out.println(added);

        ref.getWeatherStationDetails();
    }
}