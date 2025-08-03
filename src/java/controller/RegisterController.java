
package controller;

import constant.UrlConstant;
import dal.AccountDAO;
import dal.CustomerDAO;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modal.Account;
import modal.Customer;


@WebServlet(name = "RegisterController", urlPatterns = {"/register"})
public class RegisterController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet RegisterController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet RegisterController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userName = request.getParameter("username");
        String password = request.getParameter("password");
        String fullName = request.getParameter("fullname");
        String contactName = request.getParameter("contactname");
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");
        AccountDAO accdao=new AccountDAO();
        CustomerDAO cusdao=new CustomerDAO();
        if(accdao.getAccountExist(userName)==null){
            int accountId=accdao.register(new Account(0, userName, password, fullName, 2));
            if(accountId>0){
                if(cusdao.createCustomer(new Customer(0, accountId, contactName, address, phone))){
                    response.sendRedirect(UrlConstant.LOGIN_URL);
                }
                else{
                    request.setAttribute("msg","Fail to create customer");
                    request.getRequestDispatcher(UrlConstant.REGISTER_URL).forward(request, response);
                }
            }
            else{
                request.setAttribute("msg","Registration failed");
                request.getRequestDispatcher(UrlConstant.REGISTER_URL).forward(request, response);
            }
        }
        else{
            request.setAttribute("msg","Username already exists");
            request.getRequestDispatcher(UrlConstant.REGISTER_URL).forward(request, response);
        }
        
    }

}
