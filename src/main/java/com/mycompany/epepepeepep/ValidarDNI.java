/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.epepepeepep;

/**
 *
 * @author Lenovo
 */
import java.util.Scanner;

public class ValidarDNI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Introduce el número del DNI (8 dígitos): ");
        String dniNumeros = scanner.nextLine();
        
        System.out.print("Introduce la letra del DNI: ");
        char letraDNI = scanner.nextLine().toUpperCase().charAt(0);
        
        if (validarDNI(dniNumeros, letraDNI)) {
            System.out.println("El DNI es válido.");
        } else {
            System.out.println("El DNI no es válido.");
        }
        
        scanner.close();
    }

    public static boolean validarDNI(String dniNumeros, char letraDNI) {
        // Verificar que el DNI tenga 8 dígitos
        if (dniNumeros.length() != 8 || !dniNumeros.matches("\\d+")) {
            return false;
        }

        // Convertir a número
        long numeroDNI = Long.parseLong(dniNumeros);
        
        // Calcular la letra
        char letraCalculada = calcularLetraDNI(numeroDNI);
        
        // Comparar la letra calculada con la letra proporcionada
        return letraCalculada == letraDNI;
    }

    public static char calcularLetraDNI(long numeroDNI) {
        // Array de letras correspondientes
        char[] letras = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};
        
        // Calcular el índice de la letra
        int indice = (int) (numeroDNI % 23);
        
        return letras[indice];
    }
}
