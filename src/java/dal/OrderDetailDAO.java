
package dal;

import java.sql.PreparedStatement;
import modal.OrderDetail;

public class OrderDetailDAO extends DBContext{
    public void crateOrderDetail(OrderDetail detail){
        String sqlinsert="INSERT INTO OrderDetails(OrderID, ProductID, UnitPrice, Quantity) VALUES(?,?,?,?)";
        String sqlupdate="Update Products set QuantityPerUnit=QuantityPerUnit-? where ProductID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sqlinsert);
            ps.setInt(1, detail.getOrderId());
            ps.setInt(2, detail.getProductId());
            ps.setDouble(3, detail.getUnitPrice());
            ps.setInt(4, detail.getQuantity());
            ps.executeUpdate();
            
            PreparedStatement psupdate=c.prepareStatement(sqlupdate);
            psupdate.setInt(1,detail.getQuantity());
            psupdate.setInt(2,detail.getProductId());
            psupdate.executeUpdate();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
