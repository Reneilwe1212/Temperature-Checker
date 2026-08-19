<%-- 
    Document   : AcceptableStats
    Created on : 16 Aug 2026, 12:42:06 PM
    Author     : reneilwe
--%>

<%@page import="java.util.Date"%>
<%@page import="java.util.List"%>
<%@page import="ejb.ac.za.tut.Temperature"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Acceptable Page</title>
    </head>
    <body>
        <h1>List of Employees with an acceptable Temperature</h1>
        
        <%
            List<Temperature> temp = (List<Temperature>)request.getAttribute("temp");
            Integer cnt = temp.size();
        %>
        <%
            if(cnt > 0){
        %>
        
        <p>
            There are <b><%=cnt%><b/> employees with an acceptable temperature.
        </p>
       
        <table>
             <%
            for(int i =0;i < temp.size();i++){
                Temperature t = temp.get(i);
                Long employeeId = t.getEmployeeId();
                String name = t.getName();
                Integer temperature = t.getTemperature();
                Date creationDate = t.getCreationDate();
            
        %>
            <tr>
                <td>ID: </td>
                <td><%=employeeId%></td>
            </tr>
            <tr>
                <td>Name: </td>
                <td><%=name%></td>
            </tr>
            <tr>
                <td>Temperature: </td>
                <td><%=temperature%></td>
            </tr>
            <tr>
                <td>TimeStamp</td>
                <td><%=creationDate%></td>
            </tr>
            
             <%
            }
        %>
        </table>
        
        <%
            }
               else
            {
        %>
        <p>
            There are no records of employees with an acceptable temperature.
        </p>
        <%
            }
        %>
        <ul>
            <li><a href="managerPage.jsp">Manager Page</a></li>
            <li><a href="index.html">Home Page</a></li>
        </ul>
    </body>
</html>
