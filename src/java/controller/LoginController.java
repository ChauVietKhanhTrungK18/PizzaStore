
package controller;

import constant.UrlConstant;
import dal.AccountDAO;
import dal.CustomerDAO;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import modal.Account;

@WebServlet(name = "LoginController", urlPatterns = {"/login"})
public class LoginController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LoginController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LoginController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Cookie[] cookies=request.getCookies();
        if(cookies!=null){
            for (Cookie cookie : cookies) {
                    if(cookie.getName().equals("COOKIE_USERNAME")){
                        request.setAttribute("username", cookie.getValue());
                    }
                    if(cookie.getName().equals("COOKIE_PASSWORD")){
                        request.setAttribute("password", cookie.getValue());
                    }
            }
        }
        request.getRequestDispatcher(UrlConstant.LOGIN_URL).forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username=request.getParameter("username");
        String password=request.getParameter("password");
        String remember=request.getParameter("remember_me");
        AccountDAO dao=new AccountDAO();
        Account account=dao.checkLogin(username, password);
        if(account!=null){
            HttpSession session=request.getSession();
            session.setAttribute("account", account);
            Cookie usernameCookie=new Cookie("COOKIE_USERNAME",username);
            Cookie passwordCookie=new Cookie("COOKIE_PASSWORD",password);
            usernameCookie.setMaxAge(60*60*24);
            if(remember!=null){
               passwordCookie.setMaxAge(60*60*24);
            }
            else{
               passwordCookie.setMaxAge(0);
            }
            response.addCookie(usernameCookie);
            response.addCookie(passwordCookie);
            
            if(account.getType()==1){
                response.sendRedirect("products");
            }
            else if(account.getType()==2){
                CustomerDAO cus=new CustomerDAO();
                session.setAttribute("customerId", cus.getCustomerId(account.getAccountId()));
                response.sendRedirect("home");
            }
        }
        else{
            request.setAttribute("msg", "Wrong username or password!!");
            Cookie usernameCookie=new Cookie("COOKIE_USERNAME",username);
            usernameCookie.setMaxAge(0);
            response.addCookie(usernameCookie);
            request.getRequestDispatcher(UrlConstant.LOGIN_URL).forward(request, response);
        }
    }
    
}
