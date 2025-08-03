/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import constant.UrlConstant;
import dal.OrderReportDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modal.OrderReport;

/**
 *
 * @author Admin
 */
@WebServlet(name = "OrderReportController", urlPatterns = {"/report"})
public class OrderReportController extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ReportController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ReportController at " + request.getContextPath() + "</h1>");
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
        String start=request.getParameter("start");
        String end=request.getParameter("end");
        Date startDate=null;
        Date endDate=null;
        try{
            SimpleDateFormat date=new SimpleDateFormat("yyyy-MM-dd");
            startDate=date.parse(start);
            endDate=date.parse(end);
        }catch(ParseException p){
            p.printStackTrace();
        }
        OrderReportDAO dao=new OrderReportDAO();
        List<OrderReport> list=dao.report(startDate, endDate);
        request.setAttribute("start", start);
        request.setAttribute("end", end);
        request.setAttribute("listreport",list);
        request.getRequestDispatcher(UrlConstant.ORDERS_URL).forward(request, response);
    }


}
