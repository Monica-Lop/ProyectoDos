package com.proyectodos.lexico;

public enum TipoToken {
    //  PALABRAS RESERVADAS 
    DEFINIR,    
    COMO,       
    ENTERO,     
    NUMERO,        
    CADENA,    
    ESCRIBIR,   
    SI,          
    ENTONCES,   
    
    // IDENTIFICADORES Y LITERALES 
    IDENTIFICADOR,
    NUMERO_ENTERO, 
    NUMERO_DECIMAL, 
    CADENA_TEXTO, 
    
    // OPERADORES ARITMÉTICOS 
    SUMA,          
    RESTA,         
    MULTIPLICACION, 
    DIVISION,    
    MODULO,        
    IGUAL,         
    
    // SIGNOS DE PUNTUACIÓN 
    PUNTO,         
    COMA,          
    PUNTO_Y_COMA,  
    DOS_PUNTOS,    
    
    // SIGNOS DE AGRUPACIÓN 
    PARENTESIS_ABIERTO,  
    PARENTESIS_CERRADO,    
    CORCHETE_ABIERTO,    
    CORCHETE_CERRADO,      
    LLAVE_ABIERTO,      
    LLAVE_CERRADO,         
    
    // COMENTARIOS 
    COMENTARIO_LINEA,      
    COMENTARIO_BLOQUE,     
    
    // ERROR 
    ERROR                 
}