package com.proyectodos.interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.proyectodos.errores.ErrorLexico;
import com.proyectodos.errores.ErrorSintactico;
import com.proyectodos.lexico.AnalizadorLexico;
import com.proyectodos.lexico.TipoToken;
import com.proyectodos.lexico.Token;
import com.proyectodos.sintactico.AnalizadorSintactico;

/**
 * Ventana principal del compilador - Versión completa y corregida
 * ¿POR QUÉ? Interfaz gráfica completa para el compilador con análisis léxico y sintáctico
 * ¿PARA QUÉ? Cumplir con todos los requisitos del proyecto: editor, análisis, reportes, etc.
 */
public class VentanaPrincipal extends JFrame {
    
    private JTextArea areaCodigo;
    private JTextArea areaConsola;
    private JTable tablaTokens;
    private JTable tablaErrores;
    private JTable tablaConteo;
    private DefaultTableModel modeloTokens;
    private DefaultTableModel modeloErrores;
    private DefaultTableModel modeloConteo;
    
    public VentanaPrincipal() {
        inicializarInterfaz();
    }
    
    private void inicializarInterfaz() {
        setTitle("Compilador - Proyecto 2 - Análisis Léxico y Sintáctico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        crearComponentes();
        organizarLayout();
        configurarEventos();
    }
    
    private void crearComponentes() {
        // Área de código
        areaCodigo = new JTextArea();
        areaCodigo.setFont(new Font("Monospaced", Font.PLAIN, 14));
        areaCodigo.setTabSize(4);
        
        // Área de consola
        areaConsola = new JTextArea();
        areaConsola.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaConsola.setBackground(Color.BLACK);
        areaConsola.setForeground(Color.WHITE);
        areaConsola.setEditable(false);
        
        // Tablas
        String[] columnasTokens = {"Tipo de Token", "Lexema", "Línea", "Columna"};
        modeloTokens = new DefaultTableModel(columnasTokens, 0);
        tablaTokens = new JTable(modeloTokens);
        
        String[] columnasErrores = {"Símbolo", "Posición", "Descripción"};
        modeloErrores = new DefaultTableModel(columnasErrores, 0);
        tablaErrores = new JTable(modeloErrores);
        
        String[] columnasConteo = {"Lexema", "Tipo de Token", "Cantidad"};
        modeloConteo = new DefaultTableModel(columnasConteo, 0);
        tablaConteo = new JTable(modeloConteo);
    }
    
    private void organizarLayout() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Panel del editor
        JPanel panelEditor = new JPanel(new BorderLayout());
        panelEditor.setBorder(new TitledBorder("Editor de Código - Escribe tu código aquí"));
        panelEditor.add(new JScrollPane(areaCodigo), BorderLayout.CENTER);
        
        // Panel de botones
        JPanel panelBotones = crearPanelBotones();
        
        // Panel de pestañas
        JTabbedPane pestañas = new JTabbedPane();
        
        // Pestaña de tokens
        JPanel panelTokens = new JPanel(new BorderLayout());
        panelTokens.add(new JScrollPane(tablaTokens), BorderLayout.CENTER);
        pestañas.addTab("📋 Tokens Reconocidos", panelTokens);
        
        // Pestaña de errores
        JPanel panelErrores = new JPanel(new BorderLayout());
        panelErrores.add(new JScrollPane(tablaErrores), BorderLayout.CENTER);
        pestañas.addTab("❌ Errores Léxicos y Sintácticos", panelErrores);
        
        // Pestaña de conteo
        JPanel panelConteo = new JPanel(new BorderLayout());
        panelConteo.add(new JScrollPane(tablaConteo), BorderLayout.CENTER);
        pestañas.addTab("🔢 Conteo de Lexemas", panelConteo);
        
        // Pestaña de consola
        JPanel panelConsola = new JPanel(new BorderLayout());
        panelConsola.setBorder(new TitledBorder("Consola de Salida"));
        panelConsola.add(new JScrollPane(areaConsola), BorderLayout.CENTER);
        pestañas.addTab("💻 Consola", panelConsola);
        
        // Organizar en la ventana principal
        panelPrincipal.add(panelBotones, BorderLayout.NORTH);
        panelPrincipal.add(panelEditor, BorderLayout.CENTER);
        panelPrincipal.add(pestañas, BorderLayout.SOUTH);
        
        add(panelPrincipal);
    }
    
    private JPanel crearPanelBotones() {
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton btnAnalizar = new JButton("🔍 Analizar Código");
        JButton btnLimpiar = new JButton("🧹 Limpiar Todo");
        JButton btnEjemplo = new JButton("📝 Cargar Ejemplo");
        JButton btnEjemploError = new JButton("⚠️ Cargar Ejemplo con Errores");
        
        // Estilos de botones
        btnAnalizar.setBackground(new Color(70, 130, 180));
        btnAnalizar.setForeground(Color.WHITE);
        btnEjemplo.setBackground(new Color(34, 139, 34));
        btnEjemplo.setForeground(Color.WHITE);
        btnEjemploError.setBackground(new Color(255, 140, 0));
        btnEjemploError.setForeground(Color.WHITE);
        btnLimpiar.setBackground(new Color(220, 20, 60));
        btnLimpiar.setForeground(Color.WHITE);
        
        panelBotones.add(btnAnalizar);
        panelBotones.add(btnEjemplo);
        panelBotones.add(btnEjemploError);
        panelBotones.add(btnLimpiar);
        
        // Asignar eventos
        btnAnalizar.addActionListener(e -> analizarCodigo());
        btnEjemplo.addActionListener(e -> cargarEjemplo());
        btnEjemploError.addActionListener(e -> cargarEjemploConErrores());
        btnLimpiar.addActionListener(e -> limpiarTodo());
        
        return panelBotones;
    }
    
    private void configurarEventos() {
        // Eventos adicionales pueden agregarse aquí
    }
    
    private void analizarCodigo() {
        String codigo = areaCodigo.getText();
        if (codigo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingrese código para analizar", 
                "Editor Vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Limpiar resultados anteriores
            limpiarTablas();
            areaConsola.setText(""); // Limpiar consola
            
            // Crear analizador léxico
            AnalizadorLexico analizador = new AnalizadorLexico(new StringReader(codigo));
            
            // Procesar tokens
            List<Token> tokens = new ArrayList<>();
            Token token;
            
            areaConsola.append("=== INICIANDO ANÁLISIS LÉXICO ===\n");
            
            while ((token = analizador.nextToken()) != null) {
                tokens.add(token);
                agregarTokenATabla(token);
            }
            
            // Mostrar algunos tokens en consola
            int totalTokens = tokens.size();
            for (int i = 0; i < Math.min(10, totalTokens); i++) {
                areaConsola.append("Token " + (i+1) + ": " + tokens.get(i).toString() + "\n");
            }
            
            if (totalTokens > 10) {
                areaConsola.append("... y " + (totalTokens - 10) + " tokens más\n");
            }
            
            // Procesar errores léxicos
            List<ErrorLexico> erroresLexicos = analizador.getErrores();
            for (ErrorLexico error : erroresLexicos) {
                agregarErrorATabla(error);
            }
            
            // Generar conteo si no hay errores léxicos
            if (erroresLexicos.isEmpty()) {
                generarConteoLexemas(tokens);
            }
            
            // Mostrar resumen léxico
            areaConsola.append("=== ANÁLISIS LÉXICO COMPLETADO ===\n");
            areaConsola.append("Total de tokens: " + totalTokens + "\n");
            areaConsola.append("Errores léxicos: " + erroresLexicos.size() + "\n");
            
            // ✅ ANÁLISIS SINTÁCTICO (solo si no hay errores léxicos)
            if (erroresLexicos.isEmpty()) {
                areaConsola.append("\n=== INICIANDO ANÁLISIS SINTÁCTICO ===\n");
                
                AnalizadorSintactico analizadorSintactico = new AnalizadorSintactico(tokens);
                List<ErrorSintactico> erroresSintacticos = analizadorSintactico.analizar();
                
                if (erroresSintacticos.isEmpty()) {
                    areaConsola.append("✅ ANÁLISIS SINTÁCTICO EXITOSO\n");
                    areaConsola.append("✅ El código es sintácticamente correcto\n");
                } else {
                    areaConsola.append("❌ Se encontraron " + erroresSintacticos.size() + " errores sintácticos:\n");
                    for (ErrorSintactico error : erroresSintacticos) {
                        areaConsola.append("   - " + error.getReporteError() + "\n");
                        
                        // También agregar a la tabla de errores
                        modeloErrores.addRow(new Object[]{
                            error.getTokenInesperado(),
                            error.getPosicionFormateada(),
                            "[SINTÁCTICO] " + error.getDescripcion()
                        });
                    }
                }
                areaConsola.append("====================================\n");
            } else {
                areaConsola.append("❌ Análisis sintáctico omitido por errores léxicos\n");
            }
            
            areaConsola.append("\n");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error durante el análisis: " + e.getMessage(), 
                "Error de Análisis", JOptionPane.ERROR_MESSAGE);
            areaConsola.append("❌ ERROR: " + e.getMessage() + "\n");
            e.printStackTrace();
        }
    }
    
    private void cargarEjemplo() {
        String ejemplo = 
            "// Ejemplo de código CORRECTO en nuestro lenguaje\n" +
            "DEFINIR nombre COMO cadena;\n" +
            "DEFINIR edad COMO entero;\n" +
            "DEFINIR precio COMO numero;\n" +
            "\n" +
            "nombre = \"Juan Pérez\";\n" +
            "edad = 25;\n" +
            "precio = 19.99;\n" +
            "\n" +
            "ESCRIBIR(\"Hola mundo\");\n" +
            "ESCRIBIR(nombre);\n" +
            "ESCRIBIR(edad + 5);\n" +
            "ESCRIBIR(precio * 2);";
        
        areaCodigo.setText(ejemplo);
        areaConsola.append("📝 Ejemplo de código CORRECTO cargado\n");
        areaConsola.append("💡 Este código debería pasar ambos análisis sin errores\n\n");
    }
    
    private void cargarEjemploConErrores() {
        String ejemploConErrores = 
            "// Ejemplo de código con ERRORES\n" +
            "DEFINIR x COMO entero  // ERROR: Falta punto y coma\n" +
            "DEFINIR y COMO numero;\n" +
            "\n" +
            "x = 10 + * 5;          // ERROR: Operador * sin operando izquierdo\n" +
            "y = 3.14\n" +           // ERROR: Falta punto y coma
            "\n" +
            "ESCRIBIR(\"Hola mundo\"  // ERROR: Falta paréntesis de cierre\n" +
            "ESCRIBIR x );           // ERROR: Falta paréntesis de apertura\n" +
            "\n" +
            "z = 10;                 // ERROR: Variable 'z' no definida";
        
        areaCodigo.setText(ejemploConErrores);
        areaConsola.append("⚠️ Ejemplo con ERRORES cargado\n");
        areaConsola.append("💡 Este código debería mostrar errores léxicos y sintácticos\n\n");
    }
    
    private void limpiarTodo() {
        areaCodigo.setText("");
        areaConsola.setText("");
        limpiarTablas();
        areaConsola.append("🧹 Todo limpiado - Listo para nuevo código\n\n");
    }
    
    private void limpiarTablas() {
        modeloTokens.setRowCount(0);
        modeloErrores.setRowCount(0);
        modeloConteo.setRowCount(0);
    }
    
    private void agregarTokenATabla(Token token) {
        Object[] fila = {
            token.getTipo().toString(),
            token.getLexema(),
            token.getLinea(),
            token.getColumna()
        };
        modeloTokens.addRow(fila);
    }
    
    private void agregarErrorATabla(ErrorLexico error) {
        Object[] fila = {
            error.getCaracterError(),
            error.getPosicionFormateada(),
            "[LÉXICO] " + error.getDescripcion()
        };
        modeloErrores.addRow(fila);
    }
    
    private void generarConteoLexemas(List<Token> tokens) {
        // Contar frecuencia de cada lexema por tipo
        Map<String, Map<TipoToken, Integer>> conteo = new HashMap<>();
        
        for (Token token : tokens) {
            if (token.getTipo() == TipoToken.ERROR) continue;
            
            String lexema = token.getLexema();
            TipoToken tipo = token.getTipo();
            
            conteo.putIfAbsent(lexema, new HashMap<>());
            Map<TipoToken, Integer> tipos = conteo.get(lexema);
            tipos.put(tipo, tipos.getOrDefault(tipo, 0) + 1);
        }
        
        // Llenar la tabla de conteo
        for (Map.Entry<String, Map<TipoToken, Integer>> entry : conteo.entrySet()) {
            String lexema = entry.getKey();
            for (Map.Entry<TipoToken, Integer> tipoEntry : entry.getValue().entrySet()) {
                Object[] fila = {
                    lexema,
                    tipoEntry.getKey().toString(),
                    tipoEntry.getValue()
                };
                modeloConteo.addRow(fila);
            }
        }
    }
}