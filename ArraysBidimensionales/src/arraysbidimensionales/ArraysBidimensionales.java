/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arraysbidimensionales;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author Usuario
 */
public class ArraysBidimensionales {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner s = new Scanner(System.in);
       Random r = new Random();
       
       double ventas[][] = new double[4][6];
       double seccion[] = new double[4];
       double mes[] = new double[6];
       double mayorS = 0;
       double menorM = 0;
       double media = 0;
       
       //creo la tabla ventas
       for(int fila = 0; fila < 4; fila++){
           for (int columna = 0; columna < 6; columna++) {
               ventas[fila][columna] = r.nextInt(0,100);
           }
       }
       
      //suma por secciones(filas)
      for(int fila = 0; fila < 4;fila++){
          for (int columna = 0; columna < 6; columna++) {
              seccion[fila] += ventas[fila][columna];
        }
      }
      
      //suma por meses(columnas)
      for(int fila = 0; fila < 4;fila++){
          for (int columna = 0; columna < 6; columna++) {
              mes[columna] += ventas[fila][columna];
        }
      }
      
      //seccion mayor
      mayorS = seccion[0];
      for(int fila = 1; fila < 4; fila++){
          if(seccion[fila] > mayorS){
              mayorS = seccion[fila];
          }
      }
      
      //Mes menor
      menorM = mes[0];
      for(int columna = 0; columna < 6;columna++){
          if(mes[columna] < menorM){
              menorM = mes[columna];
          }
      }
      //Media  
      for (int fila = 0; fila < 4; fila++) {
            for (int columna = 0; columna < 6; columna++) {
                media += ventas[fila][columna];
            }
        }
            media = media / 24;

      
      //Mostrar
      for(int fila = 0; fila < 4; fila++){
           for (int columna = 0; columna < 6; columna++) {
               System.out.print(ventas[fila][columna] + "\t");
           }
           System.out.println("Seccion " + seccion[fila]);
       }
      
      for (int columna = 0; columna < 6; columna++) {
          System.out.print(mes[columna] + "\t");
      }
        System.out.println("");
        System.out.println("");
        System.out.println("La sección con mayor venta total es de " + mayorS);
        System.out.println("El mes con menor venta total es de " + menorM);
        System.out.println("La media total es de " + media);
      
    }
    
}
