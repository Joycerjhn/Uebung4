package h3;

public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat=14.2f;
        float fahrenheitFloat=30;

        double celsiusDouble=14.2;
        double fahrenheitDouble=30;

        fahrenheitFloat=celsiusFloat*9/5+32;
        fahrenheitDouble=celsiusDouble*9/5+32;

        System.out.println("Umrechnung in Float ist "+celsiusFloat+"°C = "+fahrenheitFloat+"°F");
        System.out.println("Umrechnung in Double ist "+celsiusFloat+"°C = "+fahrenheitFloat+"°F");

        //mit Rundungsfehlern
        System.out.printf("Mit float:  %.20f%n", fahrenheitFloat);
        System.out.printf("Mit double: %.20f%n", fahrenheitDouble);
    }
}
