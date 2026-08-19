<%-- 
    Document   : addTemperature
    Created on : 15 Aug 2026, 10:28:26 PM
    Author     : reneilwe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Temperature Page</title>
    </head>
    <body>
        <h1>Add Employee Details: </h1>
        <form action="AddServlet.do" method="POST">
            <table>
                <tr>
                    <td>Employee ID:</td>
                    <td><input type="text" name="employeeId" required=""></td>
                </tr>
                <tr>
                    <td>Employee Name: </td>
                    <td><input type="text" name="name" required=""></td>
                </tr>
                <tr>
                    <td>Employee Temperature: </td>
                    <td><input type="text" name="temperature" required=""></td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="SUBMIT"></td>
                </tr>
            </table>
        </form>
    </body>
</html>
