/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author USUARIO
 */
public class Errores {

    private String tipo;
    private String desc;
    private int linea;
    private int col;

    public Errores(String tipo, String desc, int linea, int col) {
        this.tipo = tipo;
        this.desc = desc;
        this.linea = linea;
        this.col = col;
    }

    public int getCol() {
        return col;
    }

    public String getDesc() {
        return desc;
    }

    public int getLinea() {
        return linea;
    }

    public String getTipo() {
        return tipo;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setLinea(int linea) {
        this.linea = linea;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
 
    @Override
    public String toString() {
        return "Errores: " + "tipo=" + tipo + ", desc=" + desc + ", linea=" + linea + ", col=" + col;    
    }

}
