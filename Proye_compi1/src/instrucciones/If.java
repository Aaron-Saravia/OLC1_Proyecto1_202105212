/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrucciones;

import Simbolo.Arbol;
import Simbolo.Tipo;
import Simbolo.tablasimbolos;
import Simbolo.tipoDato;
import abstracto.instruccion;
import excepciones.Errores;
import java.util.LinkedList;

/**
 *
 * @author USUARIO
 */
public class If extends instruccion {

    private instruccion condicion;
    private LinkedList<instruccion> instrucciones;

    public If(instruccion condicion, LinkedList<instruccion> instrucciones, int linea, int col) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.condicion = condicion;
        this.instrucciones = instrucciones;
    }

    @Override
    public Object Interpretar(Arbol arbol, tablasimbolos tabla) {
        var cond = this.condicion.Interpretar(arbol, tabla);
        if (cond instanceof Errores) {
            return cond;
        }

        // ver que cond sea booleano
        if (this.condicion.tipo.getTipo() != tipoDato.BOOLEANO) {
            return new Errores("SEMANTICO", "Expresion invalida",
                    this.linea, this.col);
        }

        var newTabla = new tablasimbolos(tabla);
        if ((boolean) cond) {
            for (var i : this.instrucciones) {
            }
        }
        return null;
    }
}
