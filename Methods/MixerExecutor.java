class MixerExecutor {
    public static void main(String[] args) {
        System.out.println("Main Started");

        // Call Mixer methods
        String mixerBrand = Mixer.getBrand();
        System.out.println("Mixer Brand: " + mixerBrand);

        double mixerPrice = Mixer.getPrice();
        System.out.println("Mixer Price: " + mixerPrice);

        String mixerColor = Mixer.getColor();
        System.out.println("Mixer Color: " + mixerColor);
}
}