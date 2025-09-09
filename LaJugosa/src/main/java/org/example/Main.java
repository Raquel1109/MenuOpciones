package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     //Programa para crear un ciclo
     // Y crear un menu de opciones
     Integer opcionSeleccionada=0;
     while(opcionSeleccionada != 5){
         System.out.println("Menu de opciones");
         System.out.println("************************************");
         System.out.println("Digite 1 para sumar👩‍🏫");
         System.out.println("Digita 2 para restar👩‍🏫");
         System.out.println("Digite 3 para multiplicar👩‍🏫");
         System.out.println("Digite 4 para dividir👩‍🏫");
         System.out.println("Digite 5 para SALIR del PROGRAMA🙋‍♀️");
         Scanner leeerTeclado = new Scanner(System.in);
         System.out.println("Seleccione una opción por favor ✌");
         opcionSeleccionada=leeerTeclado.nextInt();
         
     }

       }

    }
