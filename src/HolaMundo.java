
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author SFC
 */
public class HolaMundo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
//EJERCICIO 2    
//    System.out.println("Hola Java!");
    
    /*EJERCICIO 3 
    String nombre = "Astrid";
    int edad = 41;
    double altura = 1.70;
    boolean estudiante = true;
    
        System.out.println("Mi nombre es: " + nombre);
        System.out.println("Mi edad es: " + edad + " años");
        System.out.println("Mi altura es de: " + altura + " metros");
        System.out.println("Soy estudiante? " + estudiante);*/
    
    Scanner input = new Scanner(System.in);
    
        /*EJERCICIO 4 
        System.out.println("Ingresa tu nombre: ");
        String nombre = input.nextLine();
        
        System.out.println("Ingresa tu edad: ");
        int edad = input.nextInt();
        
        System.out.println("Hola "+ nombre + " tenes " + edad + " años.");*/
        
        /*EJERCICIO 5 
        System.out.println("Ingresa el primer numero: ");
        int num1 = input.nextInt();
        
        System.out.println("Ingresa el segundo numero: ");
        int num2 = input.nextInt();
        
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        double division = num1 / num2;
        
        System.out.println("La suma de " + num1 + "+" + num2 + " es: " + suma);
        System.out.println("La resta de " + num1 + "-" + num2 + " es: " + resta);
        System.out.println("La multiplicacion de " + num1 + "x" + num2 + " es: " + multiplicacion);
        System.out.println("La division de " + num1 + "/" + num2 + " es: " + division); */
        
        //EJERCICIO 6
        //System.out.println("Nombre: Juan Perez\nEdad: 30 años\nDireccion: \"calle falsa 123\"");
        
        /* EJERCICIO 8
        En enteros, Java descarta los decimales
        
        System.out.println("Ingrese el primer numero entero: ");
        int num1 = input.nextInt();
        
        System.out.println("Ingrese el segundo numero entero: ");
        int num2 = input.nextInt();
        
        int resultado = num1 / num2;
        
        System.out.println("El resultado de la divion (int) es: " + resultado); */
        
        
        //Con double, Java mantiene la parte decimal.
        /*System.out.println("Ingrese el primer numero decimal: ");
        double num1 = input.nextDouble();
        
        System.out.println("Ingrese el segundo numero decimal: ");
        double num2 = input.nextDouble();
        
        double resultado = num1 / num2;
        
        System.out.println("El resultado de la divion (double) es: " + resultado);*/
        
        //Para obtener decimales aunque empieces con enteros, podés convertir (casting)
        
        //EJERCICIO 9 
        //codigo con Error: Se está usando scanner.nextInt() para leer un texto (el nombre)
        /*System.out.println("Ingresa tu nombre: ");
        String nombre = input.nextint(); //ERROR
        
        System.out.println("Hola, " + nombre);*/
        
        /*System.out.print("Ingresa tu nombre: ");
        String nombre = input.nextLine(); // CORREGIDO: ahora lee texto
        
        System.out.println("Hola, " + nombre);*/
        
        
        
        
    
    }
    
}
