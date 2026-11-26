/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class Problema03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        int numero = 1;
        int numeroM = 1;
        int resultado = 0;
        String acumulador = "" ;
        
        while (numero<7 || numeroM<7){
            resultado = numero*numeroM+1;
            acumulador = String.format("%s\n%d ", acumulador,resultado);
            numero = numero + 1;
            numeroM = numeroM + 1;
        }
        System.out.printf("%s",acumulador); 
        
    }
    
}
