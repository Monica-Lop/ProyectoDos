package com.proyectodos.errores;

//Representa un error léxico encontrado durante el análisis lexico.

public class ErrorLexico {
    private String caracterError;
    private int linea;
    private int columna;
    private String descripcion;
    
    // Constructor para crear un nuevo error léxico.
   
    public ErrorLexico(String caracterError, int linea, int columna, String descripcion) {
        this.caracterError = caracterError;
        this.linea = linea;
        this.columna = columna;
        this.descripcion = descripcion;
    }
    
    public String getCaracterError() {
        return caracterError;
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
    
    
    // Representación en texto del error para debugging.
     
    @Override
    public String toString() {
        return String.format("Error léxico: '%s' en %s - %s",
                           caracterError, getPosicionFormateada(), descripcion);
    }
    
    // Obtiene la posición del error en formato 

    public String getPosicionFormateada() {
        return String.format("Línea %d, Columna %d", linea, columna);
    }
    
    // Genera una descripción completa del error para mostrar al usuario.
     
    public String getReporteError() {
        return String.format("Símbolo: '%s', Posición: %s, Descripción: %s",
                           caracterError, getPosicionFormateada(), descripcion);
    }
}