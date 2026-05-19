/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/Bean.java to edit this template
 */
package Empleado;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;
import java.sql.*;
import java.util.Vector;

/**
 * Proporciona el acceso desconectado a la tabla de empleados. Almacena los
 * registros en memoria y restringe el acceso si los datos no cumplen con los
 * patrones preestablecidos.
 *
 * @author Antonio Naranjo Castillo
 * @version 1.0
 * @since 16/05/2026
 */
public class EmpleadoBean implements Serializable {

    private PropertyChangeSupport propertySupport;

    // Variables de mapeo para las columnas de la tabla
    protected int id;
    protected String nombre;
    protected String apellido;
    protected String dni;
    protected String email;
    protected String telefono;
    protected String puesto;
    protected Double salario;
    protected Date fechaContratacion;
    protected int activo; // tinyint(1): 1 = activo, 0 = inactivo

    // Contenedor desconectado en memoria RAM
    private Vector listaEmpleados = new Vector();
    private BDModificadaListener receptor;

    /**
     * Almacena el mensaje que describe el último rechazo producido por el
     * componente. Queda vacío si la última operación finalizó con éxito. El
     * cliente lo consulta tras llamar al métodd addEmpleado() para saber el
     * motivo exacto del error de validación.
     */
    private String ultimoError = "";

    /**
     * Define la estructura interna para los registros del vector.
     */
    private class Empleado {

        int id;
        String nombre;
        String apellido;
        String dni;
        String email;
        String telefono;
        String puesto;
        Double salario;
        Date fechaContratacion;
        int activo; // tinyint(1) en MySQL: 1 = activo, 0 = inactivo

        Empleado(int id, String nom, String ape, String dni, String em, String tel, String p, Double sal, Date f) {
            this.id = id;
            this.nombre = nom;
            this.apellido = ape;
            this.dni = dni;
            this.email = em;
            this.telefono = tel;
            this.puesto = p;
            this.salario = sal;
            this.fechaContratacion = f;
            this.activo = 1; // Los empleados dados de alta quedan activos por defecto
        }
    }

    /**
     * Inicializa los soportes de eventos y descarga el contenido de la base de
     * datos.
     */
    public EmpleadoBean() {
        propertySupport = new PropertyChangeSupport(this);
        sincronizarMemoria();
    }

    /**
     * Vuelca el contenido completo de la tabla física en el vector de memoria.
     */
    public void sincronizarMemoria() {
        try {
            listaEmpleados.clear();
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/empresa", "root", "root");
            Statement s = con.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM empleados");

            while (rs.next()) {
                Empleado emp = new Empleado(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("dni"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getString("puesto"),
                        rs.getDouble("salario"),
                        rs.getDate("fecha_contratacion")
                );
                // Se sobreescribe el valor por defecto con el estado real almacenado en la base de datos
                emp.activo = rs.getInt("activo");
                listaEmpleados.add(emp);
            }
            rs.close();
            s.close();
            con.close();
            if (!listaEmpleados.isEmpty()) {
                seleccionarFila(0);
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Aviso Componente: Fallo al sincronizar la memoria RAM -> " + e.getMessage());
        }
    }

    /**
     * Informa sobre el tamaño actual del vector interno de datos.
     *
     * @return Número de registros cargados en memoria.
     */
    public int getCantidadEmpleados() {
        return listaEmpleados.size();
    }

    /**
     * Asigna a las propiedades del Bean el registro de la posición indicada.
     *
     * @param i Índice del elemento dentro del vector.
     */
    public void seleccionarFila(int i) {
        if (i >= 0 && i < listaEmpleados.size()) {
            Empleado emp = (Empleado) listaEmpleados.elementAt(i);
            this.id = emp.id;
            this.nombre = emp.nombre;
            this.apellido = emp.apellido;
            this.dni = emp.dni;
            this.email = emp.email;
            this.telefono = emp.telefono;
            this.puesto = emp.puesto;
            this.salario = emp.salario;
            this.fechaContratacion = emp.fechaContratacion;
            this.activo = emp.activo; // int: 1 activo, 0 inactivo
        }
    }

    /**
     * Devuelve el mensaje del último rechazo registrado por el componente. Si
     * la última operación fue exitosa, devuelve una cadena vacía.
     *
     * @return Texto descriptivo del fallo, o cadena vacía si no hubo error.
     */
    public String getUltimoError() {
        return ultimoError;
    }

    /**
     * MÉTODOS DE VALIDACIÓN que hacen del componente un elemento autónomo
     * garantizando que el Bean se valide por sí mismo independientemente del
     * agente extero que lo use.
     */
    private boolean validarDniInterno(String texto) {
        return texto != null && texto.matches("^[0-9]{8}[A-Z]$");
    }

    private boolean validarTelefonoInterno(String texto) {
        return texto != null && texto.matches("^[6-7-8-9][0-9]{8}$");
    }

    private boolean validarEmailInterno(String texto) {
        if (texto == null) {
            return false;
        }
        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
        return texto.matches(regex);
    }

    // Campo dni de valor único, se comprueban valores duplicados
    private boolean isDniDuplicado() {
        for (int i = 0; i < listaEmpleados.size(); i++) {
            if (((Empleado) listaEmpleados.elementAt(i)).dni.equalsIgnoreCase(this.dni)) {
                return true;
            }
        }
        return false;
    }

    // Campo email de valor único, se comprueba valores duplicados
    private boolean isEmailDuplicado() {
        for (int i = 0; i < listaEmpleados.size(); i++) {
            if (((Empleado) listaEmpleados.elementAt(i)).email.equalsIgnoreCase(this.email)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Registra un empleado si supera todos los filtros de validación del
     * formato.
     *
     * @throws ClassNotFoundException Si falta el controlador de la base de
     * datos.
     */
    public void addEmpleado() throws ClassNotFoundException {
        // Se limpia el error anterior antes de cada intento
        ultimoError = "";

        boolean datosValidos = true;

        // 1. Validación de campos obligatorios vacíos
        if (nombre == null || nombre.trim().isEmpty()
                || apellido == null || apellido.trim().isEmpty()
                || dni == null || dni.trim().isEmpty()) {
            ultimoError = "Nombre, apellido y DNI son campos obligatorios y no pueden estar vacíos.";
            System.out.println("Aviso Componente [Inserción Denegada]: " + ultimoError);
            datosValidos = false;
        }

        // 2. Validación de formato del documento de identidad
        if (datosValidos && !validarDniInterno(this.dni)) {
            ultimoError = "Estructura de DNI incorrecta: " + this.dni;
            System.out.println("Aviso Componente [Inserción Denegada]: " + ultimoError);
            datosValidos = false;
        }

        // 3. Validación para evitar duplicados en del campo dni (valor único)
        if (datosValidos && isDniDuplicado()) {
            ultimoError = "El DNI '" + this.dni + "' ya pertenece a un empleado existente.";
            System.out.println("Aviso Componente [Inserción Denegada]: " + ultimoError);
            datosValidos = false;
        }

        // 4. Validación de formato de la línea telefónica
        if (this.telefono == null || this.telefono.isEmpty()) {
            System.out.println("No se ha introducido teléfono o es nulo.");
        } else if (datosValidos && !validarTelefonoInterno(this.telefono)) {
            ultimoError = "Estructura de teléfono incorrecta: " + this.telefono;
            System.out.println("Aviso Componente [Inserción Denegada]: " + ultimoError);
            datosValidos = false;
        }

        // 5. Validación de formato de la dirección de correo electrónico
        if (this.email == null || this.email.isEmpty()) {
            System.out.println("No se ha introducido email o es nulo.");
        } else if (datosValidos && !validarEmailInterno(this.email)) {
            ultimoError = "Estructura de correo electrónico incorrecta: " + this.email;
            System.out.println("Aviso Componente [Inserción Denegada]: " + ultimoError);
            datosValidos = false;
        }

         // 6. Validación para evitar duplicados en del campo email (valor único)
        if (datosValidos && this.email != null && !this.email.isEmpty() && isEmailDuplicado()) {
            ultimoError = "El email '" + this.email + "' ya pertenece a un empleado existente.";
            System.out.println("Aviso Componente [Inserción Denegada]: " + ultimoError);
            datosValidos = false;
        }

        // 7. Validación para importes salariales
        if (this.salario == null) {
            System.out.println("No se ha introducido salario nulo.");
        } else if (datosValidos && salario < 0) {
            ultimoError = "El salario no puede ser inferior a cero.";
            System.out.println("Aviso Componente [Inserción Denegada]: " + ultimoError);
            datosValidos = false;
        }

        // PERSISTENCIA: Solo se ejecuta si el booleano "datosValidos" sigue siendo true tras pasar todos los filtros
        if (datosValidos) {
            try {
                // Registra y carga en memoria el (controlador de MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");
                // Se crea la comunicación con la base de datos
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost/empresa", "root", "root");
                // Se establece solo una consulta a realizar
                PreparedStatement ps = con.prepareStatement("INSERT INTO empleados (nombre, apellido, dni, email, telefono, puesto, salario, fecha_contratacion) VALUES (?,?,?,?,?,?,?,?)");

                // Se establecen los valores de cada una de las propiedades del objeto Empleado
                ps.setString(1, nombre);
                ps.setString(2, apellido);
                ps.setString(3, dni);
                ps.setString(4, email);
                ps.setString(5, telefono);
                ps.setString(6, puesto);
                ps.setDouble(7, salario);
                ps.setDate(8, fechaContratacion);

                // Ejecuta la sentencia MySQL única consulta anterior, autoCommit(true) por defecto
                ps.executeUpdate();
                sincronizarMemoria();

                // Se avisa al JFrame que los datos han cambiado
                if (receptor != null) {
                    receptor.capturarBDModificada(new BDModificadaEvent(this));
                }

                // Se cierran los recursos
                ps.close();
                con.close();
                System.out.println("[Bean] Empleado añadido con éxito.");

            } catch (SQLException e) {
                // Captura cualquier error que haya ocurrido en relación a la base de datos MySQL
                ultimoError = "Excepción SQL durante la inserción: " + e.getMessage();
                System.out.println("Aviso Componente: " + ultimoError);
            }
        }
    }

    /**
     * Elimina de la tabla física el registro que coincide con el ID
     * configurado.
     *
     * @throws ClassNotFoundException Si falta el controlador de la base de
     * datos.
     */
    public void deleteEmpleado() throws ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/empresa", "root", "root");
            PreparedStatement ps = con.prepareStatement("DELETE FROM empleados WHERE id = ?");
            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();

            // Evalúa si la clave primaria existía basándose en el retorno del motor SQL
            if (filasAfectadas > 0) {
                sincronizarMemoria(); // Actualiza el tamaño decreciente del vector
                if (receptor != null) {
                    receptor.capturarBDModificada(new BDModificadaEvent(this));
                }
            } else {
                System.out.println("Aviso Componente [Eliminación Denegada]: El ID " + id + " no figura en los registros de la base de datos.");
            }
            ps.close();
            con.close();
        } catch (SQLException e) {
            System.out.println("Aviso Componente: Excepción SQL durante el borrado -> " + e.getMessage());
        }
    }

    // ENTORNO DE EVENTOS PERSONALIZADOS
    public interface BDModificadaListener extends java.util.EventListener {

        void capturarBDModificada(BDModificadaEvent ev);
    }

    public class BDModificadaEvent extends java.util.EventObject {

        public BDModificadaEvent(Object source) {
            super(source);
        }
    }

    public void addBDModificadaListener(BDModificadaListener r) {
        this.receptor = r;
    }

    // MÉTODOS GETTERS Y SETTERS DE LAS PROPIEDADES DEL COMPONENTE
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public Date getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(Date fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
    }

    public int getActivo() {
        return activo;
    }

    public void setActivo(int activo) {
        this.activo = activo;
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        propertySupport.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        propertySupport.removePropertyChangeListener(listener);
    }
}
