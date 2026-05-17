/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaempleadobean;

import Empleado.EmpleadoBean;
import Empleado.EmpleadoBean.BDModificadaEvent;
import Empleado.EmpleadoBean.BDModificadaListener;

/**
 * Mediador del banco de pruebas. Proporciona acceso al Bean y ofrece
 * utilidades de consola para verificar el estado del vector tras cada ensayo.
 * Incluye el restablecimiento de datos para dejar la BD en estado inicial
 * al finalizar la sesión de pruebas.
 *
 * @author Antonio Naranjo Castillo
 * @version 1.0
 * @since 16/05/2026
 */
public class AccedeBD implements BDModificadaListener {

    private EmpleadoBean empleados;

    /**
     * Instancia el componente de datos y se registra en su lista de escucha.
     */
    public AccedeBD() {
        empleados = new EmpleadoBean();
        empleados.addBDModificadaListener((BDModificadaListener) this);
    }

    /**
     * Proporciona la instancia activa del componente JavaBean.
     *
     * @return El objeto EmpleadoBean de trabajo.
     */
    public EmpleadoBean getComponenteBean() {
        return empleados;
    }

    /**
     * Recorre el vector interno imprimiendo el tamaño total y las propiedades
     * de cada registro por consola.
     */
    public void imprimirListado() {
        System.out.println("\n--- LISTADO (Vector actual: " + empleados.getCantidadEmpleados() + " registros) ---");
        int total = empleados.getCantidadEmpleados();
        for (int i = 0; i < total; i++) {
            empleados.seleccionarFila(i);
            System.out.println("ID: " + empleados.getId()
                    + " | " + empleados.getNombre() + " " + empleados.getApellido()
                    + " | DNI: " + empleados.getDni()
                    + " | Puesto: " + empleados.getPuesto()
                    + " | Salario: " + empleados.getSalario() + "€");
        }
    }

    /**
     * Vacía la tabla física y repobla los trece registros del script inicial.
     * Abre y cierra la conexión JDBC de forma autónoma, siguiendo el mismo
     * patrón puntual que emplea el Bean en sus propias operaciones.
     * Solo existe en el proyecto de pruebas: no pertenece al sistema productivo.
     */
    public void restablecerBaseDeDatos() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            java.sql.Connection con = java.sql.DriverManager.getConnection(
                    "jdbc:mysql://localhost/empresa", "root", "root");
            java.sql.Statement s = con.createStatement();

            // Vacía la tabla y reinicia el contador AUTO_INCREMENT a 1
            s.executeUpdate("TRUNCATE TABLE empleados");

            String sqlMasivo = "INSERT INTO empleados "
                + "(nombre, apellido, dni, email, telefono, puesto, salario, fecha_contratacion) VALUES "
                + "('Juan',   'Pérez',    '12345678A', 'juan.perez@empresa.com',    '600123456', 'Gerente',          3500.00, '2020-01-15'),"
                + "('María',  'Gómez',    '87654321B', 'maria.gomez@empresa.com',   '600654321', 'Administrativa',   1800.50, '2021-06-10'),"
                + "('Carlos', 'López',    '11223344C', 'carlos.lopez@empresa.com',  '600987654', 'Desarrollador',    2500.75, '2022-03-20'),"
                + "('Laura',  'Martínez', '22334455D', 'laura.martinez@empresa.com','601111111', 'Marketing',        2100.00, '2021-02-14'),"
                + "('Pedro',  'Sánchez',  '33445566E', 'pedro.sanchez@empresa.com', '602222222', 'Ventas',           1900.00, '2020-11-03'),"
                + "('Ana',    'Ruiz',     '44556677F', 'ana.ruiz@empresa.com',      '603333333', 'Recursos Humanos', 2300.00, '2019-09-25'),"
                + "('Luis',   'Fernández','55667788G', 'luis.fernandez@empresa.com','604444444', 'Contabilidad',     2400.00, '2018-07-12'),"
                + "('Sofía',  'Torres',   '66778899H', 'sofia.torres@empresa.com',  '605555555', 'Diseñadora',       2200.50, '2022-01-30'),"
                + "('Jorge',  'Ramírez',  '77889900I', 'jorge.ramirez@empresa.com', '606666666', 'Soporte Técnico',  2000.75, '2023-05-18'),"
                + "('Elena',  'Navarro',  '88990011J', 'elena.navarro@empresa.com', '607777777', 'Analista',         2600.00, '2021-08-09'),"
                + "('Miguel', 'Castro',   '99001122K', 'miguel.castro@empresa.com', '608888888', 'Logística',        1950.00, '2020-04-22'),"
                + "('Carmen', 'Ortega',   '10111213L', 'carmen.ortega@empresa.com', '609999999', 'Legal',            2800.00, '2017-12-01'),"
                + "('Diego',  'Vega',     '12131415M', 'diego.vega@empresa.com',    '610000000', 'Ingeniero',        3000.00, '2019-03-15')";

            s.executeUpdate(sqlMasivo);
            s.close();
            con.close();

            // Sincroniza el vector del Bean con el estado restaurado de la tabla
            empleados.sincronizarMemoria();
            System.out.println("[Pruebas] Base de datos restaurada al estado inicial (13 registros).");

        } catch (Exception ex) {
            System.out.println("Aviso Pruebas: Error al restablecer -> " + ex.getMessage());
        }
    }

    /**
     * Intercepta la notificación de alteración del Bean tras cada operación exitosa.
     *
     * @param ev Objeto de evento que transporta la referencia al Bean emisor.
     */
    @Override
    public void capturarBDModificada(BDModificadaEvent ev) {
        System.out.println(">>>> EVENTO: La persistencia física ha cambiado.");
    }
}