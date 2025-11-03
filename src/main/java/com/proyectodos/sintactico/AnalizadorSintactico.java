package com.proyectodos.sintactico;

import java.util.ArrayList;
import java.util.List;

import com.proyectodos.errores.ErrorSintactico;
import com.proyectodos.lexico.TipoToken;
import com.proyectodos.lexico.Token;

//Analizador sintáctico para validar la gramática del lenguaje

public class AnalizadorSintactico {
    
    private List<Token> tokens;
    private int posicionActual;
    private List<ErrorSintactico> errores;
    private Token tokenActual;
    
    public AnalizadorSintactico(List<Token> tokens) {
        this.tokens = tokens;
        this.posicionActual = 0;
        this.errores = new ArrayList<>();
        this.tokenActual = tokens.isEmpty() ? null : tokens.get(0);
    }
    
    //Inicia el análisis sintáctico

    public List<ErrorSintactico> analizar() {
        System.out.println("🔍 Iniciando análisis sintáctico...");
        
        try {
            // Analizar cada instrucción hasta el final
            while (tokenActual != null) {
                if (tokenActual.getTipo() == TipoToken.DEFINIR) {
                    analizarDefinicion();
                } else if (tokenActual.getTipo() == TipoToken.ESCRIBIR) {
                    analizarEscribir();
                } else if (tokenActual.getTipo() == TipoToken.IDENTIFICADOR) {
                    analizarAsignacion();
                } else if (esFinDeArchivo()) {
                    break;
                } else {
                    // Token inesperado al inicio de instrucción
                    errorSintactico("Se esperaba DEFINIR, ESCRIBIR o IDENTIFICACADOR");
                }
            }
            
            System.out.println("Análisis sintáctico completado. Errores: " + errores.size());
            
        } catch (Exception e) {
            System.err.println(" Error inesperado en análisis sintáctico: " + e.getMessage());
            e.printStackTrace();
        }
        
        return errores;
    }
    
    //Analiza una definición de variable: DEFINIR identificador COMO tipo;
    
    private void analizarDefinicion() {
        System.out.println(" Analizando definición de variable...");
        
        // DEFINIR
        consumir(TipoToken.DEFINIR, "DEFINIR");
        
        // identificador
        if (tokenActual != null && tokenActual.getTipo() == TipoToken.IDENTIFICADOR) {
            Token identificador = tokenActual;
            avanzar();
            
            // COMO
            consumir(TipoToken.COMO, "COMO");
            
            // tipo (entero, numero, cadena)
            if (tokenActual != null && esTipoDato(tokenActual.getTipo())) {
                avanzar();
                
                // ;
                consumir(TipoToken.PUNTO_Y_COMA, ";");
                
                System.out.println("Variable definida: " + identificador.getLexema());
                
            } else {
                errorSintactico("Se esperaba un tipo de dato (entero, numero, cadena)");
            }
        } else {
            errorSintactico("Se esperaba un identificador después de DEFINIR");
        }
    }
    
    //Analiza una asignación: identificador = expresion;
     
    private void analizarAsignacion() {
        System.out.println("Analizando asignación...");
        
        // identificador
        Token identificador = tokenActual;
        avanzar();
        
        // Es igual =
        consumir(TipoToken.IGUAL, "=");
        
        // expresion
        analizarExpresion();
        
        // ;
        consumir(TipoToken.PUNTO_Y_COMA, ";");
        
        System.out.println("✅ Asignación analizada: " + identificador.getLexema());
    }
    
    //Analiza la función ESCRIBIR: ESCRIBIR ( expresion );
     
    private void analizarEscribir() {
        System.out.println("Analizando función ESCRIBIR...");
        
        // ESCRIBIR
        consumir(TipoToken.ESCRIBIR, "ESCRIBIR");
        
        // (
        consumir(TipoToken.PARENTESIS_ABIERTO, "(");
        
        // expresion
        analizarExpresion();
        
        // )
        consumir(TipoToken.PARENTESIS_CERRADO, ")");
        
        // ;
        consumir(TipoToken.PUNTO_Y_COMA, ";");
        
        System.out.println(" Función ESCRIBIR analizada correctamente");
    }
    
    //Analiza una expresión (puede ser número, cadena, identificador, o expresión aritmética)
     
    private void analizarExpresion() {
        if (tokenActual == null) {
            errorSintactico("Se esperaba una expresión");
            return;
        }
        
        switch (tokenActual.getTipo()) {
            case NUMERO_ENTERO:
            case NUMERO_DECIMAL:
            case CADENA_TEXTO:
            case IDENTIFICADOR:
                // Expresiones simples
                avanzar();
                break;
                
            case PARENTESIS_ABIERTO:
                // Expresión entre paréntesis
                avanzar(); // (
                analizarExpresion();
                consumir(TipoToken.PARENTESIS_CERRADO, ")");
                break;
                
            default:
                // Expresión aritmética
                analizarExpresionAritmetica();
                break;
        }
    }
    
    //Analiza una expresión aritmética
     
    private void analizarExpresionAritmetica() {
        // Analizar primer término
        analizarTermino();
        
        // Analizar posibles operadores de suma/resta
        while (tokenActual != null && 
               (tokenActual.getTipo() == TipoToken.SUMA || 
                tokenActual.getTipo() == TipoToken.RESTA)) {
            avanzar(); // operador
            analizarTermino();
        }
    }
    
    // Analiza un término (para multiplicación/división)
     
    private void analizarTermino() {
        // Analizar primer factor
        analizarFactor();
        
        // Analizar posibles operadores de multiplicación/división
        while (tokenActual != null && 
               (tokenActual.getTipo() == TipoToken.MULTIPLICACION || 
                tokenActual.getTipo() == TipoToken.DIVISION)) {
            avanzar(); // operador
            analizarFactor();
        }
    }
    
    //Analiza un factor (elemento básico de expresión)
     
    private void analizarFactor() {
        if (tokenActual == null) {
            errorSintactico("Se esperaba un número, identificador o expresión entre paréntesis");
            return;
        }
        
        switch (tokenActual.getTipo()) {
            case NUMERO_ENTERO:
            case NUMERO_DECIMAL:
            case IDENTIFICADOR:
                avanzar();
                break;
                
            case PARENTESIS_ABIERTO:
                avanzar(); // (
                analizarExpresion();
                consumir(TipoToken.PARENTESIS_CERRADO, ")");
                break;
                
            default:
                errorSintactico("Se esperaba un número, identificador o '('");
                avanzar(); // Recuperación: saltar token problemático
                break;
        }
    }
    
    // Verifica si el token es un tipo de dato válido
     
    private boolean esTipoDato(TipoToken tipo) {
        return tipo == TipoToken.ENTERO || 
               tipo == TipoToken.NUMERO || 
               tipo == TipoToken.CADENA;
    }
    
    //Verifica si hemos llegado al final de los tokens
    private boolean esFinDeArchivo() {
        return tokenActual == null || posicionActual >= tokens.size();
    }
    
    // Consume un token del tipo esperado
     
    private void consumir(TipoToken tipoEsperado, String descripcion) {
        if (tokenActual != null && tokenActual.getTipo() == tipoEsperado) {
            avanzar();
        } else {
            errorSintactico("Se esperaba '" + descripcion + "'");
            // No avanzar para permitir recuperación
        }
    }
    
    //Avanza al siguiente token
     
    private void avanzar() {
        posicionActual++;
        if (posicionActual < tokens.size()) {
            tokenActual = tokens.get(posicionActual);
        } else {
            tokenActual = null;
        }
    }
    
    // Registra un error sintáctico
    
    private void errorSintactico(String mensaje) {
        if (tokenActual != null) {
            errores.add(new ErrorSintactico(
                tokenActual.getLinea(),
                tokenActual.getColumna(),
                tokenActual.getLexema(),
                mensaje
            ));
            System.out.println(" Error sintáctico: " + mensaje + " - Encontrado: " + tokenActual.getLexema());
        } else {
            errores.add(new ErrorSintactico(
                1, 1, "EOF", mensaje
            ));
        }
    }
}