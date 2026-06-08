package com.iti.servlets;

import jakarta.servlet.*;

import java.io.IOException;

public class SetDataServlet extends GenericServlet {


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        ServletContext context=getServletContext();
        context.setAttribute("username","Rawan");
        context.setAttribute("password","3030");




        RequestDispatcher rd = getServletContext().getRequestDispatcher("/get");

        rd.forward(servletRequest, servletResponse);


    }
}
