/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicios91;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author isabel.marvel
 */
public class Ejercicio913 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        /**
         * 3) Genera un programa que coja los números escritos en un fichero
         * (cada uno en una línea) y muestre por pantalla el resultado de su
         * suma, de su multiplicación y la media de todos ellos (con decimales).
         */
        try {

            File f = new File("/ejercicio3.txt");
            f.createNewFile();
            Scanner sc = new Scanner(f);
        } catch (FileNotFoundException ex) {
            System.getLogger(Ejercicio913.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(Ejercicio913.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

}
