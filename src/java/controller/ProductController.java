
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

@WebServlet(name = "ProductController", urlPatterns = {"/products"})
public class ProductController extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ProductController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductController at " + request.getContextPath() + "</h1>");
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
        request.getRequestDispatcher(UrlConstant.MANAGERPRODUCT_URL).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action=request.getParameter("action");
        switch(action){
            case "insert":
                try{
                    Product pr=new Product(0,
                            request.getParameter("name"),
                            Integer.parseInt(request.getParameter("supplierId")), 
                            Integer.parseInt(request.getParameter("categoryId")), 
                            Integer.parseInt(request.getParameter("quantityPerUnit")), 
                            Double.parseDouble(request.getParameter("unitPrice")), 
                            request.getParameter("productImage"), 
                            request.getParameter("description"), 
                            "");
                    this.doInsert(request, response,pr);
                }catch(NumberFormatException n){
                    n.printStackTrace();
                }
                break;
            case "edit":
                try{
                    int id=Integer.parseInt(request.getParameter("id"));
                    String name=request.getParameter("name");
                    Double unitPrice=Double.parseDouble(request.getParameter("unitPrice"));
                    String description=request.getParameter("description");
                    String productImage=request.getParameter("productImage");
                    int categoryId=Integer.parseInt(request.getParameter("categoryId"));
                    int supplierId=Integer.parseInt(request.getParameter("supplierId"));
                    int quantityPerUnit=Integer.parseInt(request.getParameter("quantityPerUnit"));
                    Product p=new Product(id, name, supplierId, categoryId,quantityPerUnit,unitPrice, productImage, description, "");
                    this.doEdit(request, response, p);
                }
                catch(NumberFormatException n){
                    n.printStackTrace();
                }
                break;
            case "delete":
                String id=request.getParameter("id");
                this.doDelete(request, response, id);
                break;
            default:
                response.sendRedirect("products");
                break;
        }
    }
    
    protected void doDelete(HttpServletRequest request, HttpServletResponse response,String id)
            throws ServletException, IOException {
        ProductDAO dao=new ProductDAO();
        try{
            if(dao.removeProduct(Integer.parseInt(id))){
                response.sendRedirect("products");
            }
        }catch(NumberFormatException n){
            n.printStackTrace();
        }
    }
    protected void doInsert(HttpServletRequest request, HttpServletResponse response,Product pr)
            throws ServletException, IOException {
        ProductDAO dao=new ProductDAO();
        if(dao.addProduct(pr)){
            response.sendRedirect("products");
        }
    }
    protected void doEdit(HttpServletRequest request, HttpServletResponse response,Product pr)
            throws ServletException, IOException {
        ProductDAO dao=new ProductDAO();
        if(dao.updateProduct(pr)){
            response.sendRedirect("products");
        }
        else{
            request.setAttribute("msg","Edit fail. Please try again!");
            request.getRequestDispatcher(UrlConstant.EDIT_URL).forward(request, response);
        }
    }
}
