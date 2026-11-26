/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author steve
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        boolean bandera = true;
        String jugador;
        String posicion;
        int edad;
        double estatura;
        int contador = 0;

        double sumaEdades = 0;
        double sumaEstaturas = 0;

        double promedioEdades;
        double promedioEstaturas;

        String reporte = "Listado de Jugadores\n";
        String reporteEdades = "Listado de Edades\n";

        while (bandera == true) {
            System.out.println("Ingrese el nombre del jugador: ");
            jugador = entrada.nextLine();

            System.out.println("Ingrese la posición del jugador: ");
            posicion = entrada.nextLine();

            System.out.println("Ingrese la edad del jugador: ");
            edad = entrada.nextInt();

            System.out.println("Ingrese la estatura del jugador");
            estatura = entrada.nextDouble();

            entrada.nextLine();

            contador = contador + 1;

            sumaEdades = sumaEdades + edad;
            sumaEstaturas = sumaEstaturas + estatura;

            reporte = String.format("%s%d. %s -%s-, edad %d, "
                    + "estatura %.2f\n", reporte, contador, jugador,
                    posicion, edad, estatura);

            reporteEdades = String.format("%s%d\n", reporteEdades,
                    edad);

            String salir;
            System.out.println("Desea salir del ciclo, ingrese si.");
            salir = entrada.nextLine();

            if (salir.equals("si")) {
                bandera = false;
            }
        }

        promedioEdades = sumaEdades / contador;
        promedioEstaturas = sumaEstaturas / contador;

        System.out.printf("%s%sPromedio de edades: %.1f\n"
                + "Promedio de estaturas: %.2f\n", reporte,
                reporteEdades, promedioEdades, promedioEstaturas);

    }

}
