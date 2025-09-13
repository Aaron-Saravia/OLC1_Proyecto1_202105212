/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proye_f1_compi1;


import Interface.Home;
import java.io.StringReader;
/**
 *
 * @author USUARIO
 */
public class Proye_f1_compi1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Home ventana = new Home();
        ventana.setVisible(true);
        //generarCompilador();
    }
    
    public static void generarCompilador() {
        try {
            String ruta = "src/Analisis/";

            String Flex[] = {ruta + "lexico.jflex", "-d", ruta};
            jflex.Main.generate(Flex);

            String Cup[] = {"-destdir", ruta, "-parser", "parser", ruta + "parser.cup"};

            java_cup.Main.main(Cup);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
