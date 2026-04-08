<%-- 
    Document   : error
    Created on : 19 mar 2026, 2:17:12 p.m.
    Author     : Iván
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Murach's Java Servlet and JSP - Error Page</title>
        <!-- Latest compiled and minified CSS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">

        <!-- Latest compiled JavaScript -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
    </head>
    <body>
        <div class="container mt-5">
            <div class="row">
                <div class="col">

                    <h1>Error</h1>
                    <hr>
                    <p>${mensaje}</p>
                    <div class="alert alert-danger mt-2" role="alert">
                        ${error}
                    </div>

                    <p>To enter another email address, click on the Back<br>
                        button  in your browser or the Return button show below.</p>

                    <form action="" method="get">
                        <input type="hidden" name="action" value="join">
                        <input type="submit" class="btn btn-primary" value="Return">
                    </form>

                </div>
            </div>
        </div>
    </body>
</html>