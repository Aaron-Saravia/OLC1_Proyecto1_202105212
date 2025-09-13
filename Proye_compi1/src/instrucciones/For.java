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
public class For extends instruccion {

    private instruccion asignacion;
    private instruccion condicion;
    private instruccion actualizacion;
    private LinkedList<instruccion> instrucciones;

    public For(instruccion asignacion, instruccion condicion, instruccion actualizacion, LinkedList<instruccion> instrucciones, int linea, int col) {
        super(new Tipo(tipoDato.VOID), linea, col);
        this.asignacion = asignacion;
        this.condicion = condicion;
        this.actualizacion = actualizacion;
        this.instrucciones = instrucciones;
    }

    @Override
    public Object Interpretar(Arbol arbol, tablasimbolos tabla) {
        var newTabla = new tablasimbolos(tabla);

        // asignacion/declaracion
        var res1 = this.asignacion.Interpretar(arbol, newTabla);
        if (res1 instanceof Errores) {
            return res1;
        }

        //validar la condicion -> Booleano
        var cond = this.condicion.Interpretar(arbol, newTabla);
        if (cond instanceof Errores) {
            return cond;
        }

        if (this.condicion.tipo.getTipo() != tipoDato.BOOLEANO) {
            return new Errores("SEMANTICO", "La condicion debe ser bool",
                    this.linea, this.col);
        }

        while ((boolean) this.condicion.Interpretar(arbol, newTabla)) {
            //nuevo entorno
            var newTabla2 = new tablasimbolos(newTabla);


            }

            //actualizar la variable
            var act = this.actualizacion.Interpretar(arbol, newTabla);
            if (act instanceof Errores) {
                return act;
            }
        return null;
        }
    }

