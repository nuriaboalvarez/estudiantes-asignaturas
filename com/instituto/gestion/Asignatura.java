package com.instituto.gestion;


/**
 * Representa a una asignatura de instituto.
 * 
 * @author Nuria Botas Álvarez 
 * @version 09/12/2026
 */
public class Asignatura
{
    // 
    private String nombre;
    private int creditos;
    
    public void setNombre(String elNombre) {
        nombre = elNombre;
    }

    public void setCreditos(int losCreditos) {
        creditos = losCreditos;
    }
    
    public void mostrarInfoAsignatura() {
        System.out.println("--- Mostrando la información de la asignatura ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Créditos: " + creditos);
    }
}