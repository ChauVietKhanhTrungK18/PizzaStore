
package controller;

import constant.UrlConstant;
import dal.CartItemDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import modal.CartItem;

@WebServlet(name = "CartController", urlPatterns = {"/cart"})
public class CartController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CartController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CartController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session=request.getSession();
        CartItemDAO dao=new CartItemDAO();
        List<CartItem> list=new ArrayList<>();
        int customerId=(int)session.getAttribute("customerId");
        list=dao.getCart(customerId);
        double totalPrice=0;
        for (CartItem cartItem : list) {
            totalPrice+=cartItem.totalPrice();
        }
        request.setAttribute("listItem", list);
        session.setAttribute("totalPrice", totalPrice);
        request.getRequestDispatcher(UrlConstant.CART_URL).forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action=request.getParameter("action");
        HttpSession session=request.getSession();
        int customerId=(int)session.getAttribute("customerId");
        String productId_raw=request.getParameter("productId");
        CartItemDAO dao=new CartItemDAO();
        switch(action){
            case "insert":
                try{
                    int productId=Integer.parseInt(productId_raw);
                    dao.insertCart(customerId, productId);
                    response.sendRedirect("home");
                }
                catch(NumberFormatException n){
                    n.printStackTrace();
                }
                break;
            case "update":
                try{
                    int productId=Integer.parseInt(productId_raw);
                    int quantity=Integer.parseInt(request.getParameter("quantity"));
                    dao.updateCart(customerId, productId, quantity);
                    response.sendRedirect("cart");
                }
                catch(NumberFormatException n){
                    n.printStackTrace();
                }    
                break;
            case "remove":
                try{
                    int productId=Integer.parseInt(productId_raw);
                    dao.removeCart(customerId, productId);
                    response.sendRedirect("cart");
                }
                catch(NumberFormatException n){
                    n.printStackTrace();
                }    
                break;
                
        }
    }
}
