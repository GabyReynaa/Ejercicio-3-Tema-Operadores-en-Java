/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.holamundo;

/**
 *
 * @author PILARES
 */
public class EjercicioDelTema3 {
    
    //EJERCICIO 1:OPERACIÓN.
    //(89-8/3)+ (56%5)
    public static void main (String [] args){
        
        //Primera forma
    int resultado;
    resultado=(89-8/3)+ (56%5);
        System.out.println("Resultado= " +resultado);
    
     //Segunda forma:Asignamos directamente la operación a la vriable
     int resultado2=(90/3)+ (15*2);
      System.out.println("Resultado= " +resultado2);
      
      
    //EJERCICIO 2: Lógicos
    //true and (false or (6!=7 and 8>=4))
    
        System.out.println("Imprime la siguiente operación lógica");
        System.out.println("true and (false or (6!=7 and 8>=4))");
        System.out.println(true && (false ||(8!=7 && 8>=4)));
    
 }
   
}
