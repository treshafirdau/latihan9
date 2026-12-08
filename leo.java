

public class leo{

    public static double luas(double p, double l) {
        return p * l;
    }

    public static double keliling(double p, double l) {
        return 2 * (p + l);
    }

    public static void main(String[] args) {

        double panjang = 10;
        double lebar = 5;

        System.out.println("Panjang: " + panjang);
        System.out.println("Lebar: " + lebar);

        System.out.println("Luas: " + luas(panjang, lebar));
        System.out.println("Keliling: " + keliling(panjang, lebar));
    }
}


    public static double fahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double kelvin(double c) {
        return c + 273.15;
    }

    public static double reamur(double c) {
        return c * 4 / 5;
    }

    public static void main(String[] args) {

        double celsius = 100;

        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + fahrenheit(celsius));
        System.out.println("Kelvin: " + kelvin(celsius));
        System.out.println("Reamur: " + reamur(celsius));
    }
