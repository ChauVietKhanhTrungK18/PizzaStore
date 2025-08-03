
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import modal.OrderReport;

public class OrderReportDAO extends DBContext{
    public List<OrderReport> report(Date start,Date end){
        List<OrderReport> list=new ArrayList<>();
        String sql="select o.OrderID,o.OrderDate,p.ProductID,p.ProductName,od.Quantity,o.TotalAmount\n" +
                    "from Orders o join OrderDetails od on o.OrderID=od.OrderID\n" +
                    "join Products p on p.ProductID=od.ProductID\n" +
                    "where o.OrderDate between ? and ?\n" +
                    "order by o.TotalAmount desc";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setDate(1, new java.sql.Date(start.getTime()));
            ps.setDate(2, new java.sql.Date(end.getTime()));
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                list.add(new OrderReport(rs.getInt("OrderID"), rs.getDate("OrderDate"), rs.getInt("ProductID"), rs.getString("ProductName"),rs.getInt("Quantity"), rs.getDouble("TotalAmount")));
            }
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
}
