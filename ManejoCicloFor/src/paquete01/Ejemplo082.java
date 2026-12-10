/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package paquete01;

/**
 *
 * @author steve
 */
public class Ejemplo082 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        for (int i = 1; i <= 100; i++) {
            System.out.printf("%d\n", i);
            for (int contador = 1; contador <= i; contador++) {
                System.out.printf("->%d\n", contador);
            }
        }
    }

}
