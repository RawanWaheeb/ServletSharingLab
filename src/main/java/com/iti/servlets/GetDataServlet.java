package com.iti.servlets;

import jakarta.servlet.*;


import java.io.IOException;

public class GetDataServlet extends GenericServlet {


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        ServletContext context=getServletContext();
        String username=(String) context.getAttribute("username");
        String password=(String) context.getAttribute("password");

        String country = context.getInitParameter("Country");


        servletResponse.getWriter().println("Username: " + username);
        servletResponse.getWriter().println("Password: " + password);
        servletResponse.getWriter().println("Country: " + country);








    }
}
