/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrucciones;

import Simbolo.*;
import abstracto.instruccion;
import excepciones.Errores;

/**
 *
 * @author USUARIO
 */
public class Print extends instruccion {

    private instruccion expresion;

    public Print(instruccion expresion, int linea, int col) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.expresion = expresion;
    }

    @Override
    public Object Interpretar(Arbol arbol, tablasimbolos tabla) {
        var resultado = this.expresion.Interpretar(arbol, tabla);
        if (resultado instanceof Errores) {
            return resultado;
        }
        arbol.Print(resultado.toString());
        return null;
    }

}
