
package controller;

import constant.UrlConstant;
import dal.CartItemDAO;
import dal.CustomerDAO;
import dal.OrderDAO;
import dal.OrderDetailDAO;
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
import modal.Order;
import modal.OrderDetail;


@WebServlet(name = "OrderController", urlPatterns = {"/order"})
public class OrderController extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet OrderController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OrderController at " + request.getContextPath() + "</h1>");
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
        HttpSession session=request.getSession();
        int customerId=(int)session.getAttribute("customerId");
        CustomerDAO cusdao=new CustomerDAO();
        String address=cusdao.getAddress(customerId);
        List<CartItem> list=new ArrayList<>();
        CartItemDAO cartdao=new CartItemDAO();
        list=cartdao.getCart(customerId);
        Order or=new Order();
        or.setCustomerId(customerId);
        or.setFreight(30);
        or.setOrderDate(new java.util.Date());
        or.setRequiredDate(new java.util.Date());
        or.setShippedDate(null);
        or.setTotalAmount((Double)session.getAttribute("totalPrice"));
        or.setShipAddress(address);
        OrderDAO ordao= new OrderDAO();
        int orid=ordao.createOrder(or);
        OrderDetailDAO ordetail=new OrderDetailDAO();
        for (CartItem cartItem : list) {
            ordetail.crateOrderDetail(new OrderDetail(orid, cartItem.getProduct().getId(),cartItem.getProduct().getUnitPrice(), cartItem.getQuantity()));
        }
        cartdao.clearCart(customerId);
        request.setAttribute("ordermsg", "Order successfully!!");
        request.getRequestDispatcher(UrlConstant.CART_URL).forward(request, response);
    }


}
