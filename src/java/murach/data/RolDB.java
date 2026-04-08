/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package murach.data;

import java.util.List;
import murach.business.Rol;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;

/**
 *
 * @author Wyrnm
 */
public class RolDB {

    /**
     * Retorna la lista de roles dados de alta en la bd
     *
     * @return
     */
    public static List<Rol> getAllRols() {
        // Obtiene una instancia del ConnectionPool para gestionar las conexiones a la base de datos
        ConnectionPool pool = ConnectionPool.getInstance();

        // Obtiene una conexión del pool
        Connection connection = pool.getConnection();

        PreparedStatement ps = null;
        ResultSet rs = null;

        // Consulta para obtener todos los usuarios
        String query = "SELECT * FROM rol";

        try {
            // Prepara la declaración SQL
            ps = connection.prepareStatement(query);

            // Ejecuta la consulta
            rs = ps.executeQuery();

            // Colección para almacenar la lista de usuarios
            ArrayList<Rol> roles = new ArrayList<>();

            // Creamos un objeto de tipo user
            Rol rol = null;

            // Se recorre la lista de elementos encontrados en la bd
            while (rs.next()) {
                rol = new Rol();
                rol.setId(rs.getInt("Id"));
                rol.setNombre(rs.getString("Nombre"));
                rol.setDescripcion(rs.getString("Descripcion"));

                roles.add(rol); //se agrega el elemento a la colección.
            }

            return roles;
        } catch (SQLException e) {
            System.out.println(e);
            Error.descripcion = e.getMessage();
            return null;
        } finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }// Fin del método getAllUsers

    /**
     * Retorna los datos de un rol que Concuerde con el id especificado
     *
     * @param id // id del rol
     * @return
     */
    public static Rol findRolById(int id) {
        ConnectionPool pool = ConnectionPool.getInstance();
        Connection connection = pool.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;

        String query = "SELECT * FROM rol "
                + "WHERE Id = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            Rol rol = null;
            if (rs.next()) {
                rol = new Rol();

                rol.setId(rs.getInt("Id"));
                rol.setNombre(rs.getString("Nombre"));
                rol.setDescripcion(rs.getString("Descripcion"));
            }
            return rol;
        } catch (SQLException e) {
            System.out.println(e);
            Error.descripcion = e.getMessage();
            return null;
        } finally {
            DBUtil.closeResultSet(rs);
            DBUtil.closePreparedStatement(ps);
            pool.freeConnection(connection);
        }
    }
}
