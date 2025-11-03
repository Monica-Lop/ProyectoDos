package com.proyectodos.lexico;

public class Token {
    private TipoToken tipo;
    private String lexema;
    private int linea;
    private int columna;
    
    // Constructor para crear un nuevo token.
 
    public Token(TipoToken tipo, String lexema, int linea, int columna) {
        this.tipo = tipo;
        this.lexema = lexema;
        this.linea = linea;
        this.columna = columna;
    }
 
    public TipoToken getTipo() { 
        return tipo; 
    }
    
    public String getLexema() { 
        return lexema; 
    }
    
    public int getLinea() { 
        return linea; 
    }
    
    public int getColumna() { 
        return columna; 
    }
    

    // Representación en texto del token 
    
    @Override
    public String toString() {
        return String.format("Token[%s, '%s', línea=%d, columna=%d]", 
                           tipo, lexema, linea, columna);
    }
    
    // Verifica si este token es del tipo especificado.
     
    public boolean esDeTipo(TipoToken tipoEsperado) {
        return this.tipo == tipoEsperado;
    }
    
    // Obtiene la posición del token 
   
    public String getPosicionFormateada() {
        return String.format("Línea %d, Columna %d", linea, columna);
    }
}