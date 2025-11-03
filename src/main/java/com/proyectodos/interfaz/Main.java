package com.proyectodos.interfaz;

//Punto de entrada principal del programa

public class Main {
    
    public static void main(String[] args) {
        
        try {
            // Crear y mostrar la ventana principal
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
            
            System.out.println("Interfaz iniciada correctamente");
        } catch (Exception e) {
            System.err.println("Error al iniciar la interfaz: " + e.getMessage());
            e.printStackTrace();
        }
    }
}