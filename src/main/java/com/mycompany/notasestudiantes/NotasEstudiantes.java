/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.notasestudiantes;

/**
 *
 * @author HP
 */
import java.util.ArrayList;
import java.util.Scanner;

public class NotasEstudiantes {

   public static void main(String[] args) {

        ArrayList<Double> notas = new ArrayList<>();
        try (Scanner sc = new Scanner(System.in)) {
            int opcion;
            
            do {
                System.out.println("\n--- REGISTRO DE NOTAS ---");
                System.out.println("1. Agregar nota");
                System.out.println("2. Mostrar notas");
                System.out.println("3. Calcular promedio");
                System.out.println("4. Eliminar nota");
                System.out.println("5. Salir");
                System.out.print("Elige una opción: ");
                opcion = sc.nextInt();
                
                switch (opcion) {
                    
                    case 1 -> {
                        System.out.print("Ingrese la nota: ");
                        double nota = sc.nextDouble();
                        notas.add(nota);
                        System.out.println("Nota agregada.");
                    }
                        
                    case 2 -> {
                        System.out.println("\nLista de notas:");
                        for (double n : notas) {
                            System.out.println(n);
                        }
                    }
                        
                    case 3 -> {
                        double suma = 0;
                        for (double n : notas) {
                            suma += n;
                        }
                        if (!notas.isEmpty()) {
                            double promedio = suma / notas.size();
                            System.out.println("Promedio: " + promedio);
                        } else {
                            System.out.println("No hay notas.");
                        }
                    }
                        
                    case 4 -> {
                        System.out.print("Ingrese la posición de la nota a eliminar (empieza en 0): ");
                        int pos = sc.nextInt();
                        if (pos >= 0 && pos < notas.size()) {
                            notas.remove(pos);
                            System.out.println("Nota eliminada.");
                        } else {
                            System.out.println("Posición inválida.");
                        }
                    }
                        
                    case 5 -> System.out.println("Saliendo...");
                        
                    default -> System.out.println("Opción inválida.");
                }
                
            } while (opcion != 5);
        }
    }
}
  
