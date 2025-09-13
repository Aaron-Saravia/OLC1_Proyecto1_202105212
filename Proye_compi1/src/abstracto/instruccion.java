/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstracto;

import Simbolo.Arbol;
import Simbolo.Tipo;
import Simbolo.tablasimbolos;

/**
 *
 * @author USUARIO
 */
public abstract class instruccion {
    public Tipo tipo;
    public int linea;
    public int col;

    public instruccion(Tipo tipo, int linea, int col) {
        this.tipo = tipo;
        this.linea = linea;
        this.col = col;
    }
    
    public abstract Object Interpretar(Arbol arbol, tablasimbolos tabla );

}
