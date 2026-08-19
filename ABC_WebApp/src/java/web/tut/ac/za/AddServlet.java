/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package web.tut.ac.za;

import ejb.ac.za.tut.Temperature;
import entities.ejb.tut.ac.za.TemperatureFacadeLocal;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author reneilwe
 */
public class AddServlet extends HttpServlet {
    
    @EJB TemperatureFacadeLocal tfl;
   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
            Long employeeId =Long.parseLong(request.getParameter("employeeId"));
            String name = request.getParameter("name");
            Integer temperature = Integer.parseInt(request.getParameter("temperature"));
            
            String tempOutcome = checkTempterature(temperature);
            
            /*String dobStr = request.getParameter("dob");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-mm-dd");
            Date dob = sdf.parse(dobStr);*/
            
            Temperature temp = CreateTemp(employeeId,name,temperature,tempOutcome);
            tfl.create(temp);
            
            RequestDispatcher rd = request.getRequestDispatcher("addOutcome.jsp");
            rd.forward(request, response);
            
        
        
        
        
        
    }

    private String checkTempterature(Integer temperature) {
        
        
        String reading ;
        if(temperature <= 38){
            reading = "Acceptable";
        }
        else{
            reading = "High";
        }
        return reading;
    }

    private Temperature CreateTemp(Long employeeId, String name, Integer temperature, String tempOutcome) {
        Temperature t = new Temperature();
        t.setEmployeeId(employeeId);
        t.setName(name);
        t.setTemperature(temperature);
        t.setTempOutcome(tempOutcome);
        t.setCreationDate(new Date());
        return t;
    }

    

}
