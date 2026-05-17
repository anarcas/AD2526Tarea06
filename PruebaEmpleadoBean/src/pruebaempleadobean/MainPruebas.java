/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebaempleadobean;

import java.util.Scanner;

/**
 * Dirige secuencialmente las etapas del banco de pruebas del sistema.
 * Gestiona la toma de decisiones final para volver al estado inicial.
 * * @author Antonio Naranjo Castillo
 * @version 1.0
 * @since 16/05/2026
 */
public class MainPruebas {

    /**
     * Ejecuta la secuencia principal del programa de simulación por consola.
     * * @param args Argumentos del sistema de comandos de la terminal.
     */
    public static void main(String[] args) {
        AccedeBD gestion = new AccedeBD();
        Pruebas simulador = new Pruebas(gestion);
        
        System.out.println("=================================================");
        System.out.println("   INICIANDO BANCO DE PRUEBAS DESACOPLADO        ");
        System.out.println("=================================================");

        // Muestra el listado de arranque en frío (13 registros)
        gestion.imprimirListado();

        // Ejecución ordenada de los escenarios de error y acierto
        simulador.ejecutarEnsayosDeFormato();
        simulador.ejecutarEnsayoDuplicado();
        simulador.ejecutarInclusionCorrecta();
        simulador.ejecutarEnsayoBorradoInexistente();

        System.out.println("\n=================================================");
        System.out.println("      FIN DE LAS SIMULACIONES DE SEGURIDAD       ");
        System.out.println("=================================================");
        
        // Muestra el listado final reflejando el incremento del vector (14 registros)
        gestion.imprimirListado();

        // Cuestionario de interactividad
        Scanner teclado = new Scanner(System.in);
        System.out.print("\n¿Desea restablecer la base de datos al estado original? (S/N): ");
        String respuesta = teclado.nextLine();

        if (respuesta.equalsIgnoreCase("S")) {
            System.out.println("\nRestaurando estado inicial...");
            gestion.restablecerBaseDeDatos();
            gestion.imprimirListado(); // Muestra el listado restaurado para confirmar el tamaño final del vector (13)
        } else {
            System.out.println("\nProceso cerrado. Los cambios introducidos permanecen guardados.");
        }
        
        teclado.close();
    }
}