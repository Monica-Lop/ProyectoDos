package com.proyectodos.errores;

// Representa un error sintáctico encontrado durante el análisis
 
public class ErrorSintactico {
    private int linea;
    private int columna;
    private String descripcion;
    private String tokenInesperado;
    
    public ErrorSintactico(int linea, int columna, String tokenInesperado, String descripcion) {
        this.linea = linea;
        this.columna = columna;
        this.tokenInesperado = tokenInesperado;
        this.descripcion = descripcion;
    }
    
    public int getLinea() {
        return linea;
    }
    
    public int getColumna() {
        return columna;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public String getTokenInesperado() {
        return tokenInesperado;
    }
    
    @Override
    public String toString() {
        return String.format("Error sintáctico en línea %d, columna %d: %s", 
                           linea, columna, descripcion);
    }
    
    public String getReporteError() {
        return String.format("Línea %d, Columna %d: %s (símbolo: '%s')", 
                           linea, columna, descripcion, tokenInesperado);
    }
    
    public String getPosicionFormateada() {
        return String.format("Línea %d, Columna %d", linea, columna);
    }
}