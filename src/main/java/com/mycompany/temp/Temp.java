/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.temp;

/**
 *
 * @author MAU PALACIOS
 */
public class Temp {

    public static void main(String[] args) {
       // matriz 3D
        int[][][] clima = {
            // Ciudad 1: Ambato
            {
                //semana 1
                {16, 15, 17, 18, 21, 19, 12}, //Lunes a Domingo
                //semana 2
                {14, 20, 16, 15, 21, 18, 19}
            },
            // Ciudad 2: Puyo
            {
                //semana 1
                {24, 25, 23, 21, 25, 24, 23},
                //semana 2
                {25, 26, 24, 27, 22, 25, 24}
            }
        };
        
        //ciudades escogidas  
        String[] ciudad = {"Ambato", "Puyo"};
        String[] semana = {"Temperatura promedio Semana 1", "Temperatura promedio Semana 2"};
        
        //calcular promedios
        System.out.println("Promedio de temperatura por ciudad y semana:");
        for (int x = 0; x < clima.length; x++) { // Para Ciudades
            for (int z = 0; z < clima[x].length; z++) { // Para Semanas
                double suma = 0;
                int conteo = 0;
                
                //Sumar temperaturas semanales de cada ciudad
                for (int y = 0; y < clima[x][z].length; y++) { // Días
                    suma += clima[x][z][y];
                    conteo++;
                }
                
                //Calcular promedio
                double promedio = suma / conteo;
                
                //Mostrar resultado
                System.out.printf("%s, %s: %.2f°C%n", 
                    ciudad[x], semana[z], promedio);
            }
        }
   
    }
}
    

