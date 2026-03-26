<%-- 
    Document   : confirmar-eliminacion
    Created on : 25 mar 2026, 7:35:48 a.m.
    Author     : Iván
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Murach's Java Servlets and JSP - Confirmación de Eliminación</title>
        <!-- Latest compiled and minified CSS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">

        <!-- Latest compiled JavaScript -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
        <style>
            .texto-negrita{
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <div class='container mt-5'>
            <div class='row'>
                <div class='col-lg-6'>
                    <h1>Confirmar Eliminación</h1>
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
                    <p>Esta seguro que desea eliminar el usuario con el<br>
                        email: <span class="texto-negrita">${email}</span></p>
                </div>
            </div>
        </div>

        <div class="container">
            <div class="row text-start">
                <div class="col">                    
                    <td><a href="emailList?action=aceptar-eliminacion&email=${email}" class="btn btn-danger" role="button">Eliminar</a></td>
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