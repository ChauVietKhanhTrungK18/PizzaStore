package controller;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import constant.UrlConstant;
import dal.CategoryDAO;
import dal.ProductDAO;
import dal.SupplierDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modal.Category;
import modal.Product;
import modal.Supplier;

/**
 *
 * @author Admin
 */
@WebServlet(urlPatterns = {"/home"})
public class HomeControl extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet HomeControl</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet HomeControl at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ProductDAO dao=new ProductDAO();
        List<Product> listP=dao.listAllProducts();
        SupplierDAO sdao=new SupplierDAO();
        List<Supplier> listS=sdao.listAllSuppliers();
        CategoryDAO cdao=new CategoryDAO();
        List<Category> listC=cdao.listAllCategories();
        request.setAttribute("listP", listP);
        request.setAttribute("listC", listC);
        request.setAttribute("listS", listS);
        request.getRequestDispatcher(UrlConstant.HOME_URL).forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }


}
