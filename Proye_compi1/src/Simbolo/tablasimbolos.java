/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Simbolo;

import java.util.HashMap;

/**
 *
 * @author USUARIO
 */
public class tablasimbolos {
    private tablasimbolos tablaAnterior;
    private HashMap<String, Object> tablaActual;
    private String nombre;

    public tablasimbolos() {
        this.tablaActual = new HashMap<>();
        this.nombre = "";
    }

    public tablasimbolos(tablasimbolos tablaAnterior) {
        this.tablaAnterior = tablaAnterior;
        this.tablaActual = new HashMap<>();
        this.nombre = "";
    }

    public tablasimbolos getTablaAnterior() {
        return tablaAnterior;
    }

    public void setTablaAnterior(tablasimbolos tablaAnterior) {
        this.tablaAnterior = tablaAnterior;
    }

    public HashMap<String, Object> getTablaActual() {
        return tablaActual;
    }

    public void setTablaActual(HashMap<String, Object> tablaActual) {
        this.tablaActual = tablaActual;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean setVariable(simbolo s) {
        simbolo busqueda
                = (simbolo) this.tablaActual.get(
                        s.getId().
                                toLowerCase());
        if (busqueda == null) {
            this.tablaActual.put(s.getId().toLowerCase(),
                    s);
            return true;
        }
        return false;
    }
    
    public simbolo getVariable(String id) {
        for (tablasimbolos i = this; i != null; i = i.getTablaAnterior()) {
            simbolo busqueda = (simbolo) i.tablaActual.
                    get(id.toLowerCase());
            if (busqueda != null) {
                return busqueda;
            }
        }
        return null;
    }
}
