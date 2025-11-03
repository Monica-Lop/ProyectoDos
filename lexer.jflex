package com.proyectodos.lexico;

import com.proyectodos.errores.ErrorLexico;
import com.proyectodos.lexico.TipoToken;
import java.util.ArrayList;
import java.util.List;


%%

// Configuración de JFlex
%class AnalizadorLexico
%public
%type Token
%function nextToken
%line
%column
%unicode

%{
    // Variables para almacenar errores
    private List<ErrorLexico> errores = new ArrayList<>();
    
    // Método para crear tokens
    private Token crearToken(TipoToken tipo, String lexema) {
        return new Token(tipo, lexema, yyline + 1, yycolumn + 1);
    }
    
    // Método para obtener errores
    public List<ErrorLexico> getErrores() {
        return errores;
    }
    
    // Método para limpiar errores
    public void limpiarErrores() {
        errores.clear();
    }
%}

// DEFINICIONES LÉXICAS 
Letra = [a-zA-Z]
Digito = [0-9]
Espacio = [ \t\r\n]

Identificador = {Letra} ({Letra}|{Digito})*
NumeroEntero = {Digito}+
NumeroDecimal = {Digito}+ \. {Digito}+
CadenaTexto = \" ([^\"]*) \"
ComentarioLinea = "//" [^\r\n]*
ComentarioBloque = "/*" ~"*/"

%%

// REGLAS LÉXICAS 

// PALABRAS RESERVADAS 
"DEFINIR"      { return crearToken(TipoToken.DEFINIR, yytext()); }
"COMO"         { return crearToken(TipoToken.COMO, yytext()); }
"entero"       { return crearToken(TipoToken.ENTERO, yytext()); }
"numero"       { return crearToken(TipoToken.NUMERO, yytext()); }
"cadena"       { return crearToken(TipoToken.CADENA, yytext()); }
"ESCRIBIR"     { return crearToken(TipoToken.ESCRIBIR, yytext()); }
"SI"           { return crearToken(TipoToken.SI, yytext()); }
"ENTONCES"     { return crearToken(TipoToken.ENTONCES, yytext()); }

// LITERALES E IDENTIFICADORES 
{Identificador} { return crearToken(TipoToken.IDENTIFICADOR, yytext()); }
{NumeroEntero}  { return crearToken(TipoToken.NUMERO_ENTERO, yytext()); }
{NumeroDecimal} { return crearToken(TipoToken.NUMERO_DECIMAL, yytext()); }
{CadenaTexto}   { return crearToken(TipoToken.CADENA_TEXTO, yytext()); }

// OPERADORES 
"+"             { return crearToken(TipoToken.SUMA, yytext()); }
"-"             { return crearToken(TipoToken.RESTA, yytext()); }
"*"             { return crearToken(TipoToken.MULTIPLICACION, yytext()); }
"/"             { return crearToken(TipoToken.DIVISION, yytext()); }
"%"             { return crearToken(TipoToken.MODULO, yytext()); }
"="             { return crearToken(TipoToken.IGUAL, yytext()); }

// SIGNOS DE PUNTUACIÓN 
"."             { return crearToken(TipoToken.PUNTO, yytext()); }
","             { return crearToken(TipoToken.COMA, yytext()); }
";"             { return crearToken(TipoToken.PUNTO_Y_COMA, yytext()); }
":"             { return crearToken(TipoToken.DOS_PUNTOS, yytext()); }

// SIGNOS DE AGRUPACIÓN 
"("             { return crearToken(TipoToken.PARENTESIS_ABIERTO, yytext()); }
")"             { return crearToken(TipoToken.PARENTESIS_CERRADO, yytext()); }
"["             { return crearToken(TipoToken.CORCHETE_ABIERTO, yytext()); }
"]"             { return crearToken(TipoToken.CORCHETE_CERRADO, yytext()); }
"{"             { return crearToken(TipoToken.LLAVE_ABIERTO, yytext()); }
"}"             { return crearToken(TipoToken.LLAVE_CERRADO, yytext()); }

// COMENTARIOS (IGNORAR) 
{ComentarioLinea}  { /* Ignorar */ }
{ComentarioBloque} { /* Ignorar */ }

// ESPACIOS (IGNORAR) 
{Espacio}       { /* Ignorar */ }

// ERRORES 
[^]             { 
                  String caracter = yytext();
                  String descripcion = "Carácter no válido en el lenguaje";
                  errores.add(new ErrorLexico(caracter, yyline + 1, yycolumn + 1, descripcion));
                  return crearToken(TipoToken.ERROR, caracter);
                }