package com.data;
import java.sql.Connection; // conexion a la base de datos
import java.sql.PreparedStatement; // prepara la sentencia de sql, y permite ejecutar consultas parametrizadas
import java.sql.ResultSet; // guarda el resultado de una consulta a la base de datos
import java.sql.SQLException; // captura excepciones relacionadas con la base de datos
import java.util.ArrayList; //permite crear listas dinamicas
import java.util.List; // tipo de dato lista, para almacenar objetos de manera ordenada
import com.model.personal; // aqui solo se importa la clase personal, para poder usarla en este archivo
import java.sql.Date;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Medel
 */
public class personalDAO {
    Conexion miConexion = new Conexion(); // se crea un objeto de la clase conexion, para poder usar sus metodos


    public List<personal> consulta() {
        List<personal> lista = new ArrayList<>(); // se crea una lista dinamica de tipo personal, para almacenar los objetos de tipo personal que se obtengan de la base de datos
        String sql = "SELECT * FROM personal"; // se crea la sentencia sql para obtener todos los registros de la tabla persona

        try{
        Connection conn = miConexion.conectar(); // se establece la conexion a la base de datos
        PreparedStatement ps = conn.prepareStatement(sql); // se prepara la sentencia sql para obtener todos los registros de la tabla persona
        ResultSet rs = ps.executeQuery(); // se ejecuta la consulta y se guarda el resultado en un objeto de tipo ResultSet

        while(rs.next()){ // se recorre el objeto ResultSet, que contiene los registros de la tabla persona
            personal p = new personal(); // se crea un objeto de tipo personal, para almacenar los datos de cada registro
            p.setIdPersona(rs.getInt("idPersona")); // se obtiene el valor de la columna idPersona y se asigna al objeto p
            p.setNombre(rs.getString("nombre")); // se obtiene el valor de la columna nombre y se asigna al objeto p
            p.setApellidos(rs.getString("apellido")); // se obtiene el valor de la columna apellidos y se asigna al objeto p
            p.setCorreo(rs.getString("correo")); // se obtiene el valor de la columna correo y se asigna al objeto p
            p.setFecha(rs.getString("f_nac")); // se obtiene el valor de la columna fecha y se asigna al objeto p
            p.setSexo(rs.getString("sexo")); // se obtiene el valor de la columna sexo y se asigna al objeto p

            lista.add(p); // se agrega el objeto p a la lista dinamica
        }
            


    }catch(SQLException e){
        System.out.println("Excepción: " + e.toString()); // se captura la excepcion y se imprime en consola

        
    }
    
    return lista; // se retorna la lista de objetos de tipo personal

}
    
    public void guardar(personal personal){
    
        String sql = "insert into personal(nombre, apellido, correo, f_nac, sexo)" + 
        "values(?,?,?,?,?);";

        try {
            Connection conn = miConexion.conectar(); // se establece la conexion a la base de datos
        PreparedStatement ps = conn.prepareStatement(sql); // se prepara la sentencia sql para obtener todos los registros de la tabla persona
        ps.setString(1, personal.getNombre());
        ps.setString(2, personal.getApellidos());
        ps.setString(3, personal.getCorreo());
        ps.setDate(4, Date.valueOf(personal.getFecha()));
        ps.setString(5, personal.getSexo());
        
        ps.executeUpdate();




            
        } catch (SQLException ex) {
        System.out.println("exception: " + ex.toString());    
    }
        
    }
    
    public boolean eliminar(int id){
        String sql = "delete from personal where idPersona = ?";
        try{
            Connection con = miConexion.conectar();
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            } finally {
                miConexion.cerrarConexion();
            }
        }catch(SQLException ex){
            System.out.println("Exception: " + ex.toString());
            return false;
        }
    }
    
    public boolean actualizar(personal Persona){
        String sql = "UPDATE personal SET nombre = ?, apellido = ?, correo = ?, f_nac = ?, sexo = ? WHERE idPersona = ?";

        try{
            Connection con = miConexion.conectar();
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, Persona.getNombre());
                ps.setString(2, Persona.getApellidos());
                ps.setString(3, Persona.getCorreo());
                ps.setDate(4, Date.valueOf(Persona.getFecha()));
                ps.setString(5, Persona.getSexo());
                ps.setInt(6, Persona.getIdPersona());
                return ps.executeUpdate() > 0;
            } finally {
                miConexion.cerrarConexion();
            }
        }catch(SQLException ex){
            System.out.println("Exception: " + ex.toString());
            return false;
        }
    }
    
        
}
