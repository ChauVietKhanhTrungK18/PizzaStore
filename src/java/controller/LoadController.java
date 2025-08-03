/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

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
@WebServlet(name = "LoadController", urlPatterns = {"/load"})
public class LoadController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LoadController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LoadController at " + request.getContextPath() + "</h1>");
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
        String action=request.getParameter("action");
        String id_raw=request.getParameter("id");
        
        if(action==null || id_raw==null){
            response.sendRedirect("products");
        }
        try{
            int id=Integer.parseInt(id_raw);
            ProductDAO dao=new ProductDAO();
            SupplierDAO sdao=new SupplierDAO();
            CategoryDAO cdao=new CategoryDAO();

            Product p=dao.getProductById(id);
            List<Supplier> listS=sdao.listAllSuppliers();
            List<Category> listC=cdao.listAllCategories();
//            Category cate=cdao.getCategoryById(p.getCategoryId());
//            Supplier supp=sdao.getSupplierById(p.getSupplierId());
            
            request.setAttribute("p", p);
            request.setAttribute("listC", listC);
            request.setAttribute("listS", listS);
            if(action.equals("edit")){
                request.getRequestDispatcher(UrlConstant.EDIT_URL).forward(request, response);
            }else if(action.equals("details")){
//                request.setAttribute("cate", cate.getCategoryName());
//                request.setAttribute("supp", supp.getCompanyName());
                request.getRequestDispatcher(UrlConstant.DETAIL_URL).forward(request, response);
            }
            else{
                response.sendRedirect("products");
            }
            
        }
        catch(NumberFormatException n){
            n.printStackTrace();
            response.sendRedirect("products");
        }
    }


}
