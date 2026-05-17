/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebabeans_antonio_naranjocastillo;

/**
 * Valida los formatos lógicos de las cadenas de texto del cliente. Facilita
 * expresiones regulares para el control previo en interfaces gráficas.
 *
 * @author Antonio Naranjo Castillo
 * @version 1.0
 * @since 16/05/2026
 */
public class Validacion {

    /**
     * Comprueba si el texto introducido cumple el formato clásico del DNI (sin
     * guión).
     *
     * @param dni Texto con el documento a evaluar.
     * @return true si contiene 8 números y una letra mayúscula, false en caso
     * contrario.
     */
    public static boolean dni(String dni) {
        if (dni == null) {
            return false;
        }
        return dni.matches("^[0-9]{8}[A-Z]$");
    }

    /**
     * Comprueba si el texto introducido cumple el formato de un teléfono
     * convencional.
     *
     * @param telefono Texto con el número a evaluar.
     * @return true si tiene 9 dígitos numéricos y se inicia con 6, 7, 8 o 9.
     */
    public static boolean telefono(String telefono) {
        if (telefono == null) {
            return false;
        }
        return telefono.matches("^[6-7-8-9][0-9]{8}$");
    }

    /**
     * Comprueba si el texto introducido se adapta al estándar básico de un
     * email.
     *
     * @param email Texto con la dirección a evaluar.
     * @return true si cumple con el esquema básico de correo electrónico.
     */
    public static boolean email(String email) {
        if (email == null) {
            return false;
        }
        String regexEmail = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
        return email.matches(regexEmail);
    }
}
