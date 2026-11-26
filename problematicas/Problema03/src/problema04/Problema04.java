package problema04;
import java.util.Locale;
import java.util.Scanner;

public class Problema04 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int contador = 1;
        int limite = 8;
        int numerador = 1;
        int denominador = 1;
        double resultado = 0;
        String reporte = "";

        while (contador <= limite) {

            if (contador % 2 == 0) {
                resultado = resultado - (double) numerador / denominador;

                reporte = String.format("%s - %d/%d",
                        reporte, numerador, denominador);
            } else {
                resultado = resultado + (double) numerador / denominador;

                if (contador == 1) {
                    reporte = String.format("%d", numerador);
                } else {
                    reporte = String.format("%s + %d/%d",
                            reporte, numerador, denominador);
                }
            }

            denominador = denominador + 2;
            contador = contador + 1;
        }

        System.out.printf("%s = %.6f\n", reporte, resultado);
    }
}