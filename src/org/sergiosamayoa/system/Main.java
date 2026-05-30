
package org.sergiosamayoa.system;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in); 
        Integer num, op, mayor, menor;
        Integer [] numbers = new Integer [100];
        
        System.out.println("Cuantos numeros desea agregar a la lista?");
        num = leer.nextInt();  
        
        llenarVector(numbers, num, leer);
       
        System.out.println("-------------------------------------");
        System.out.println("Ahora se va a mostrar el vector lleno");
        System.out.println("");
        mostrarVector(numbers, num);
        
    }
    
    public static void llenarVector(Integer[] v, Integer num, Scanner leer){
        for(int i=0; i< num; i++){
            System.out.println("Ingrese el numero "+ (i+1)+" : ");
            v[i]= leer.nextInt();
            
        }
    }
    public static void mostrarVector(Integer[] v, Integer num){
        for (int i=0; i<num; i++){
            System.out.println(v[i]);
        }
    }
}
