package com.instituto.gestion;


/**
 * Representa a un estudiante de instituto.
 * 
 * @author Nuria Botas Álvarez 
 * @version 04/02/2026
 */
public class Estudiante {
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
        System.out.println("Nota media: " + notaMedia);
    }
    
    /**
     * Método para actualizar la nota media del estudiante.
     * No devuelve nada (void).
     */
    public void setNotaMedia (double nuevaNota) {
        //'nuevaNota' es un PARÁMETRO (un tipo de variable local)
        // 'notaMedia' es un ATRIBUTO (variable de instancia)
        notaMedia = nuevaNota;
        
        // 'mensaje' es una VARIABLE LOCAL prura
        // Solo existe desde que se declara hasta que se cierra el método
        String mensaje = "AVISO: La nota ha sido actualizada.";
        System.out.println(mensaje);
    }
    
    /**
     * Método que comprueba si el estudiante ha aprobado.
     * Utiliza una sentencia condicional (if).
     * Devuelve 'true' si ha aprobado, 'false' si no.
     */
    public boolean estaAprobado() {
        boolean resultado = false;
        // Un bloque de código para el 'if'
        if (notaMedia >= 5.0) {
            resultado = true; // Sentencia
        } else {
            // Un bloque de código para 'else'
            resultado = false; //Sentencia
        }
        return resultado;
    }
    
    /**
     * Método público (getter) para leer el nombre del estudiante.
     * Es necesario porque el atributo 'nombre' es private.
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Método público (getter) para leer la edad del estudiante.
     * Es necesario porque el atributo 'edad' es private.
     */
    public int getEdad() {
        return edad;
    }
    
    /**
     * Método público (getter) para leer la nota media del estudiante.
     * Es necesario porque el atributo 'notaMedia' es private.
     */
    public double getNotaMedia() {
        return notaMedia;
    }
    
         /**
     * Método público (setter) para asignar un nombre al estudiante.
     * Es necesario porque el atributo 'nombre' es private.
     */
    public void setNombre(String nuevoNombre) {
        nombre = nuevoNombre;
    }
    
    /**
     * Método público (setter) para asignar una edad al estudiante.
     */
    public void setEdad(int nuevaEdad) {
        edad = nuevaEdad;
    }
}