/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.suma.de.numeros;

/**
 *
 * @author Admin
 */
public class Sumatoria {
    public static void main(String[] args) {
        
        //5. Realizar un programa que imprima la sumatoria de los números del 1 al 50 utilizando ciclos "do while".

            int suma=0;
            int cont=1;
        do{             
                System.out.println(suma);
                suma=suma+cont;
                cont++;                        
            }while(suma<=50);
        
            System.out.println("la sumatoria total es: " + suma);
    }
}
