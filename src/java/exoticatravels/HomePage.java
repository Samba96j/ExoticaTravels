package exoticatravels;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author MOYIZABA
 */
@WebServlet(urlPatterns = {"/HomePage"})
public class HomePage extends HttpServlet {

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet HomePage</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<table border='0' bgcolor='#000080' align='top' width='100%' style='height:100px'>");
            out.println("<tr>");
            out.println("<td bgcolor='#000080' align='center'>");
            out.println("<font style='font-family: 'Arial Rounded MT Bold' Gadget, sans-serif;' size='+4' color='#FFE4B5'>Exotica Travels</font>");
            out.println("</td>");
            out.println("<td bgcolor='#000080' align='center' width='150'>");
            out.println("<img src='Images/CompanyLogo.jfif' width='200' height='120' align='right'/>");
            out.println("</td>");
            out.println("</tr>");
            out.println("</table>");
            out.println("<br>");
            out.println("<B><I><font style='font-family : 'Brush Script MT Italics', Gadget, sans-serif;' size='+1' color='darkblue'>Exotica Travels is a travel management company established by Jordan Desilva in Colombo, Sri Lanka. Today under the chairmanship of Jim Henry, the company has spread across the country."
                    +"It provides online air tickets booking. In addition, it provides hotel suite booking in various exotic locations all over the world."
                    + " Moreover, it provides rental car bookings. To avail the travel package services kindly log on to the website.</B></I>");
            out.println("</br>");
            out.println("<form method='Post' action='SubmitServlet'>");
            out.println("<table cellspacing='10' align='center'>");
            out.println("<tr>");
            out.println("<td><font color='darkblue' size='+2'>LOGIN AS :");
            out.println("</tr>");
            out.println("</td>");
            out.println("</table>");
            out.println("<table cellspacing='10' align='center' border='2' bordercolor='black'>");
            out.println("<tr><td bordercolor='white'><input type='Radio' value='existinguser' name='r2' CHECKED>Existing User");
            out.println("<tr><td bordercolor='white'><input type='Radio' value='newuser' name='r2'>New user");
            out.println("<tr><td bordercolor='white'><input type='Submit' value='Submit'>");
            out.println("</table>");
            out.println("</form>");
            //out.println("<h1>Servlet HomePage at " + request.g() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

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
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
