
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import modal.Order;

public class OrderDAO extends DBContext{
    public int createOrder(Order order){
        String sql="INSERT INTO [dbo].[Orders]([CustomerID],[OrderDate],[RequiredDate],[ShippedDate],[Freight],[ShipAddress],[TotalAmount]) VALUES(?,?,?,?,?,?,?)";
        try{
            PreparedStatement ps=c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1, order.getCustomerId());
            ps.setTimestamp(2, new Timestamp(order.getOrderDate().getTime()));
            ps.setTimestamp(3, new Timestamp(order.getRequiredDate().getTime()));
            ps.setTimestamp(4, order.getShippedDate()!=null? new Timestamp(order.getShippedDate().getTime()) : null );
            ps.setDouble(5, order.getFreight());
            ps.setString(6, order.getShipAddress());
            ps.setDouble(7, order.getTotalAmount());
            int result=ps.executeUpdate();
            if(result>0){
                ResultSet rs=ps.getGeneratedKeys();
                if(rs.next()){
                    return rs.getInt(1);
                }
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return -1;
    }
}
