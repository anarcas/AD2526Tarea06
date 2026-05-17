/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebabeans_antonio_naranjocastillo;

import Empleado.EmpleadoBean;
import Empleado.EmpleadoBean.BDModificadaEvent;
import Empleado.EmpleadoBean.BDModificadaListener;

/**
 * Mediador del proyecto de producción. Enlaza la vista gráfica con el
 * componente JavaBean y gestiona la recepción del evento personalizado. No
 * contiene lógica de pruebas ni acceso directo a JDBC.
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
     * Intercepta la notificación de alteración del Bean tras cada operación
     * exitosa. La vista reacciona a este evento actualizando el ComboBox de
     * IDs.
     *
     * @param ev Objeto de evento que transporta la referencia al Bean emisor.
     */
    @Override
    public void capturarBDModificada(BDModificadaEvent ev) {
        System.out.println(">>>> EVENTO: La persistencia física ha cambiado.");
    }
}
