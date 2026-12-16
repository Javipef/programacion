/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arrays.bidimensionales;
import java.util.Random;
import java.util.Scanner;
/*
 *
 * @author javi
 */
public class adicional2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Random r = new Random();
    Scanner s = new Scanner(System.in);
    
    int a[] = new int [10];
    int b[] = new int [10];
    int c[] = new int [20];
    
        //asignacion valores a y b
        for (int i = 0; i < 10; i++) {
            a[i] = r.nextInt(0,100);
        }
        
        for (int i = 0; i < 10; i++) {
            b[i] = r.nextInt(0,100);
        }
        
        //mezcla de arrays
        for (int i = 0; i < 10; i++) {
            c[2*i] = a[i];
            c[2*i+1] = b[i];
            
        }
        
        //mostrar array a
        System.out.println("array a:");
        for (int i = 0; i < 10; i++) {
            System.out.print(a[i] + "\t");
        }
        System.out.println("");
        //mostrar array b
        System.out.println("array b:");
        for (int i = 0; i < 10; i++) {
            System.out.print(b[i] + "\t");
        }
        System.out.println("");
        //mostrar array c
        System.out.println("array c:");
        for (int i = 0; i < 20; i++) {
            System.out.print(c[i] + "\t");
            if(i == 9){
                System.out.println("");
            }
        }
        System.out.println("");
        int rotacion = 0;
        System.out.println("Introduzca las posiciones que quiere mover hacia la derecha(1 - 19)");
        rotacion = s.nextInt();
        while(rotacion > 19 || rotacion < 1){
            System.out.println("Introduzcala de nuevo, esta vez entre 1 y 19");
            rotacion = s.nextInt();
        }
        
        //rotacion
        for(int i = 0;i < rotacion;i++){
            int ultimo = c[c.length -1];
            for(int j = c.length -1;j > 0;j--){
                c[j] = c[j-1];
            }
            c[0] = ultimo;
        }
        
        //array rotado
        System.out.println("array c:");
        for (int i = 0; i < 20; i++) {
            System.out.print(c[i] + "\t");
            if(i == 9){
                System.out.println("");
            }
        }
        
    }
}
