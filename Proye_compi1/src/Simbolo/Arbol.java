/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Simbolo;

import abstracto.instruccion;
import excepciones.Errores;
import java.util.LinkedList;

/**
 *
 * @author USUARIO
 */
public class Arbol {
    private LinkedList<instruccion> instrucciones;
    private String consola;
    private tablasimbolos tablaGlobal;
    private LinkedList<Errores> errores; 

    public Arbol(LinkedList<instruccion> instrucciones) {
        this.instrucciones = instrucciones;
        this.consola = "";
        this.tablaGlobal = new tablasimbolos();
        this.errores = new LinkedList<>();
    }

    public LinkedList<instruccion> getInstrucciones() {
        return instrucciones;
    }

    public void setInstrucciones(LinkedList<instruccion> instrucciones) {
        this.instrucciones = instrucciones;
    }

    public String getConsola() {
        return consola;
    }

    public void setConsola(String consola) {
        this.consola = consola;
    }

    public tablasimbolos getTablaGlobal() {
        return tablaGlobal;
    }

    public void setTablaGlobal(tablasimbolos tablaGlobal) {
        this.tablaGlobal = tablaGlobal;
    }

    public LinkedList<Errores> getErrores() {
        return errores;
    }

    public void setErrores(LinkedList<Errores> errores) {
        this.errores = errores;
    }

    public void Print(String valor){
        this.consola += valor + "\n";   
    }
}
