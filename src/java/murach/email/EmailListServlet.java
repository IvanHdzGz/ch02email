/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package murach.email;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import murach.business.Rol;
import murach.business.User;
import murach.data.RolDB;
import murach.data.UserDB;

/**
 *
 * @author Iván
 */
public class EmailListServlet extends HttpServlet {

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/index.jsp";

        // Get current action
        String action = request.getParameter("action");

        if (action == null) {
            action = "join"; //default action
        }

        // Perform action and set URL to appropiate page
        if (action.equals("join")) {

            // Creamos una lista para recuperar todos los roles y mostrarlos en select
            List<Rol> roles = RolDB.getAllRols();

            // Creamos el atributo roles para pasarlo mediante el método request a la página de index.jsp
            request.setAttribute("roles", roles);

            url = "/index.jsp";
        } else if (action.equals("modificar")) { //condicional para realizar modificaciones
            // Obtenemos el email pasado como parámetro
            String email = request.getParameter("email");

            // Creamos un objeto de tipo user y buscamos sus datos en la bd
            User user = UserDB.findUserById(email);

            // Creamos una lista para mandar todos los roles
            List<Rol> roles = RolDB.getAllRols();

            // Establecemos el atributo user para mostrar sus datos en la página
            request.setAttribute("user", user);

            // Enviamos la lista de roles
            request.setAttribute("roles", roles);

            url = "/editar.jsp";
        } else if (action.equals("editar-usuario")) { // se almacenan los cambios en la bd
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            int id = Integer.parseInt(request.getParameter("miRol")); //obtiene el Id. del rol

            // Obtenemos un objeto de tipo rol con el id. del rol obtenido anteriormente
            Rol rol = RolDB.findRolById(id);

            // Store data in User object and save User Object in database
            User user = new User(firstName, lastName, email, rol);
            int result = UserDB.update(user);

            // Si resultado es mayor que 0 entonces se realizó con éxito la operación
            if (result > 0) {
                request.setAttribute("mensaje", "Los cambios han sido guardados");
                request.setAttribute("user", user);
                url = "/thanks.jsp"; // the "thanks" page
            } else {
                request.setAttribute("mensaje", "Hubo un problema al querer editar la información en la base de datos");
                request.setAttribute("error", murach.data.Error.descripcion);
                url = "/error.jsp";
            }

        } else if (action.equals("eliminar")) { //pide confirmación para eliminar el usuario
            // Obtenemos el email del usuario a eliminar
            String email = request.getParameter("email");

            // Pasamos a la página confirmar-eliminación el email a eliminar
            request.setAttribute("email", email);

            url = "/confirmar-eliminacion.jsp";
        } else if (action.equals("aceptar-eliminacion")) { //efectua la eliminación del usuario
            String email = request.getParameter("email");

            int result = UserDB.delete(email);

            if (result > 0) {
                // Volvemos a realizar una consulta para actualizar la lista de usuarios
                List<User> users = UserDB.getAllUsers();

                // Establecemos el valor del atributo users con la lista obtenida de usuarios
                request.setAttribute("users", users);

                url = "/listado-de-usuarios.jsp";
            } else {
                request.setAttribute("mensaje", "Hubo un problema al querer eliminar el usuario de la base de datos");
                request.setAttribute("error", murach.data.Error.descripcion);
                url = "/error.jsp";
            }
        } else if (action.equals("listado")) {
            // Declaramos un objeto de tipo ArrayList
            List<User> users = UserDB.getAllUsers();

            // Establecemos el valor del atributo users con la lista obtenida de usuarios
            request.setAttribute("users", users);

            // Especificamos la página a mostrar
            url = "/listado-de-usuarios.jsp";
        } else if (action.equals("add")) {
            // Se obtienen los datos del formulario para registrar un nuevo usuario
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            int id = Integer.parseInt(request.getParameter("miRol"));

            // Obtenemos un objeto de tipo rol con el id. del rol obtenido anteriormente
            Rol rol = RolDB.findRolById(id);

            // Store data in User object and save User Object in database
            User user = new User(firstName, lastName, email, rol);
            int result = UserDB.insert(user);

            // Si resultado es mayor que 0 entonces se realizó con éxito la operación
            if (result > 0) {
                request.setAttribute("mensaje", "El usuario fue dado de alta en la bd");
                request.setAttribute("user", user);
                url = "/thanks.jsp"; // the "thanks" page
            } else {
                request.setAttribute("mensaje", "Hubo un problema al querer guardar la información en la base de datos");
                request.setAttribute("error", murach.data.Error.descripcion);
                url = "/error.jsp";
            }
        }

        // Forward request and response objects to specified URL
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

}
