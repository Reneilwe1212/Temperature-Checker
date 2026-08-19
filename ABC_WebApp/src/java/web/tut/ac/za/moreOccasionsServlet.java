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
import java.util.List;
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
public class moreOccasionsServlet extends HttpServlet {

    @EJB TemperatureFacadeLocal tfl;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Temperature> temp = tfl.RepeatingHighRecords();
        request.setAttribute("temp", temp);
        
        RequestDispatcher rd = request.getRequestDispatcher("RepeatOutcome.jsp");
        rd.forward(request, response);
        
    }

    

}
