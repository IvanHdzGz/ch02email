<%-- 
Document   : editar
Created on : 25 mar 2026, 8:40:17 a.m.
Author     : Iván
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="utf-8">
        <title>Murach's Java Servlets and JSP - Editar Usuario</title>
        <!-- Latest compiled and minified CSS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">

        <!-- Latest compiled JavaScript -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
    </head>
    <body>
        <div class='container mt-5'>
            <div class='row'>
                <div class='col-lg-6'>
                    <h1>Editar usuario</h1>
                </div>
                <div class='col-lg-6 text-end'>
                    <button class="btn btn-info" role="button" onclick='regresar();'>Listado de Usuarios</button>
                </div>
                <div class='col'>
                    <hr>
                </div>
            </div>
        </div>

        <div class='container'>
            <div class='row'>
                <div class='col'>
                    <form action='emailList' method='post' accept-charset="UTF-8">
                        <input type="hidden" name="action" value="editar-usuario">

                        <div class='mb-3 mt-3'>
                            <label for="email" class="form-label">Email:</label>
                            <input type="email" class="form-control" id="email" 
                                   placeholder="Enter email" name="email" value="${user.email}" required readonly>
                        </div>

                        <div class='mb-3 mt-3'>
                            <label for="first-name" class="form-label">First Name:</label>
                            <input type="text" class="form-control" id="firstName" 
                                   placeholder="Enter Name" name="firstName" value="${user.firstName}" required>
                        </div>

                        <div class='mb-3 mt-3'>
                            <label for="last-name" class="form-label">Last Name:</label>
                            <input type="text" class="form-control" id="lastName" 
                                   placeholder="Enter Last Name" name="lastName" value="${user.lastName}" required>
                        </div>

                        <div class='mb-3 mt-3'>
                            <label for='miSelect'>Rol: </label>
                            <select class='form-control' id='miRol' name='miRol'>
                                <!-- uso de JSTL para iterar el ArrayList -->
                                <c:forEach var="opcion" items="${roles}">
                                    <option value='${opcion.id}' ${opcion eq user.rol.nombre ? 'selected' : ''}>${opcion.nombre}</option>
                                </c:forEach>
                            </select>
                        </div>

                        <button type="submit" class="btn btn-primary">Enviar</button>
                    </form>
                </div>
            </div>
        </div>
        <script>
            function regresar() {
                window.history.back();
            }
        </script>
    </body>
</html>