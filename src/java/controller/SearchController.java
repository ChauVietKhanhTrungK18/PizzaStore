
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


@WebServlet(name = "SearchController", urlPatterns = {"/search"})
public class SearchController extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet SearchController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SearchController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id_raw=request.getParameter("id");
        ProductDAO dao=new ProductDAO();
        SupplierDAO sdao=new SupplierDAO();
        List<Supplier> listS=sdao.listAllSuppliers();
        CategoryDAO cdao=new CategoryDAO();
        List<Category> listC=cdao.listAllCategories();

        try{
            int id=Integer.parseInt(id_raw);
            List<Product> list=dao.getProductByCategory(id);
            request.setAttribute("listP", list);
            request.setAttribute("listC", listC);
            request.setAttribute("listS", listS);
            request.getRequestDispatcher(UrlConstant.HOME_URL).forward(request, response);
        }
        catch(NumberFormatException n){
            n.printStackTrace();
        }
        
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword=request.getParameter("keyword").trim();
        if(keyword==null){
            keyword="";
        }
        ProductDAO dao=new ProductDAO();
        SupplierDAO sdao=new SupplierDAO();
        List<Supplier> listS=sdao.listAllSuppliers();
        CategoryDAO cdao=new CategoryDAO();
        List<Category> listC=cdao.listAllCategories();
        List<Product> list=dao.searchProduct(keyword);
        request.setAttribute("keyword", keyword);
        request.setAttribute("listP", list);
        request.setAttribute("listC", listC);
        request.setAttribute("listS", listS);
        request.getRequestDispatcher(UrlConstant.HOME_URL).forward(request, response);
    }

}
