/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expresiones;

import Simbolo.Arbol;
import Simbolo.Tipo;
import Simbolo.tablasimbolos;
import abstracto.instruccion;

/**
 *
 * @author USUARIO
 */
public class Original extends instruccion{
    private Object valor;

    public Original(Object valor, Tipo tipo, int linea, int col) {
        super(tipo, linea, col);
        this.valor = valor;
    }

    public Object Interpretar(Arbol arbol, tablasimbolos tabla) {
        return this.valor;
    }

}
