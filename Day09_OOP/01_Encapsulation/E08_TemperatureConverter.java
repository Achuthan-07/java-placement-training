public class E08_TemperatureConverter {
    static class Temperature {
        private double kelvin;

        public void setCelsius(double celsius) {
            setKelvin(celsius + 273.15);
        }

        public void setFahrenheit(double fahrenheit) {
            setKelvin((fahrenheit - 32) * 5.0 / 9.0 + 273.15);
        }

        public void setKelvin(double kelvin) {
            if (kelvin < 0) {
                throw new IllegalArgumentException("Below absolute zero");
            }
            this.kelvin = kelvin;
        }

        public double getCelsius() {
            return kelvin - 273.15;
        }

        public double getFahrenheit() {
            return (getCelsius() * 9.0 / 5.0) + 32;
        }

        public double getKelvin() {
            return kelvin;
        }
    }

    public static void main(String[] args) {
        Temperature t = new Temperature();
        t.setCelsius(37);
        System.out.printf("C: %.2f, F: %.2f, K: %.2f%n", t.getCelsius(), t.getFahrenheit(), t.getKelvin());
    }
}
