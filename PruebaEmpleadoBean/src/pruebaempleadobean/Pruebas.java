/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaempleadobean;

import java.sql.Date;

/**
 * Fuerza situaciones límite sobre el componente para demostrar su robustez.
 * Intenta realizar acciones con datos corruptos, repetidos o inexistentes.
 * * @author Antonio Naranjo Castillo
 * @version 1.0
 * @since 16/05/2026
 */
public class Pruebas {

    private AccedeBD control;

    /**
     * Construye el entorno de pruebas vinculando el mediador del sistema.
     * * @param control Instancia del gestor de acceso a datos.
     */
    public Pruebas(AccedeBD control) {
        this.control = control;
    }

    /**
     * Ejecuta inserciones usando formatos de texto incorrectos en campos clave.
     */
    public void ejecutarEnsayosDeFormato() {
        System.out.println("\n[PRUEBA 1] Forzando inserciones con formatos erróneos...");
        // Inserción con DNI corrupto
        probarInsercionVulnerable("Carlos", "Erroneo", "123DNI", "carlos@empresa.com", "600123456", "Junior", 1500.0);
        // Inserción con Teléfono corrupto
        probarInsercionVulnerable("Carlos", "Erroneo", "11223344K", "carlos@empresa.com", "999", "Junior", 1500.0);
        // Inserción con Correo electrónico corrupto
        probarInsercionVulnerable("Carlos", "Erroneo", "11223344K", "carlos-erroneo", "600123456", "Junior", 1500.0);
    }

    /**
     * Intenta duplicar el documento de identidad de un trabajador de fábrica.
     */
    public void ejecutarEnsayoDuplicado() {
        System.out.println("\n[PRUEBA 2] Intentando duplicar un DNI existente (Juan Pérez)...");
        probarInsercionVulnerable("Impostor", "López", "12345678A", "impostor@empresa.com", "611223344", "Cajero", 1200.0);
    }

    /**
     * Registra un empleado aportando información válida y estructuralmente correcta.
     */
    public void ejecutarInclusionCorrecta() {
        System.out.println("\n[PRUEBA 3] Insertando un registro con datos válidos...");
        probarInsercionVulnerable("Francisco", "Javier Utrera", "44552211X", "f.javier@empresa.com", "655112233", "Analista", 2900.0);
    }

    /**
     * Solicita la remoción de una clave numérica inexistente en la tabla física.
     */
    public void ejecutarEnsayoBorradoInexistente() {
        System.out.println("\n[PRUEBA 4] Intentando eliminar un ID inexistente...");
        control.getComponenteBean().setId(99999);
        try {
            control.getComponenteBean().deleteEmpleado();
        } catch (ClassNotFoundException ex) {
            System.out.println("Aviso Aplicación: Error de controlador -> " + ex.getMessage());
        }
    }

    // Configura de forma temporal los campos lógicos del JavaBean y solicita añadir
    private void probarInsercionVulnerable(String nom, String ape, String dni, String email, String tel, String puesto, double sal) {
        control.getComponenteBean().setNombre(nom);
        control.getComponenteBean().setApellido(ape);
        control.getComponenteBean().setDni(dni);
        control.getComponenteBean().setEmail(email);
        control.getComponenteBean().setTelefono(tel);
        control.getComponenteBean().setPuesto(puesto);
        control.getComponenteBean().setSalario(sal);
        control.getComponenteBean().setFechaContratacion(Date.valueOf("2026-05-16"));
        
        try {
            control.getComponenteBean().addEmpleado();
        } catch (ClassNotFoundException ex) {
            System.out.println("Aviso Aplicación: Error de controlador -> " + ex.getMessage());
        }
    }
}