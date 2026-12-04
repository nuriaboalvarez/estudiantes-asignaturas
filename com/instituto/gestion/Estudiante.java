package com.instituto.gestion;


/**
 * Representa a un estudiante de instituto.
 * 
 * @author Nuria Botas Álvarez 
 * @version 04/02/2026
 */
public class Estudiante
{
    // Esta es la definion de la clase
    // (Aquí dentro ira nuestro nuevo código)
    
    // --- Atributos (Variables de Instancia) ---
    // Almacenan el estado (los datos) del objeto Estudiante
    private String nombre;
    private int edad;
    private double notaMedia; // Un número decimal para la nota 
    
    /**
     * Método para mostrar la informacion del estudiante por consola.
     */
    public void mostrarInformacion() {
        // Este es el bloque de código del método
        
        //Esto es una sentencia
        System.out.println("--- Ficha de Estudiante ---");
        
        // Otra sentencia
        System.out.println("Nombre: " + nombre);
        
        // Y otra sentencia
        System.out.println("Edad: " + edad);
    }
}