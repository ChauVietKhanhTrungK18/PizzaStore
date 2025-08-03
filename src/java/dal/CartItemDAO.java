
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modal.CartItem;
import modal.Product;

public class CartItemDAO  extends DBContext{
    public List<CartItem> getCart(int CustomerID){
        List<CartItem> list= new ArrayList<>();
        String sql="select * from Cart t join Products p on t.ProductID=p.ProductID where CustomerID=?";
        try{
//                            Product pr=new Product();
//                pr.setCategoryName(rs.getString("ProductName"));
//                CartItem item=new CartItem(pr, rs.getInt("Quantity"));
//                list.add(item);
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, CustomerID);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Product pr=new Product(rs.getInt("ProductID"), rs.getString("ProductName"), rs.getInt("SupplierID"), rs.getInt("CategoryID"), rs.getInt("QuantityPerUnit"),rs.getDouble("UnitPrice"), rs.getString("ProductImage"), rs.getString("Description"),"");
                CartItem item=new CartItem(pr, rs.getInt("Quantity"));
                list.add(item);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
    public void insertCart(int CustomerId, int productId){
        String check="select * from Cart where CustomerID=? and ProductID=?";
        String insert="insert into Cart values(?,?,1)";
        String update="update Cart set Quantity=Quantity+1 where CustomerID=? and ProductID=?";
        try{
            PreparedStatement ps=c.prepareStatement(check);
            ps.setInt(1, CustomerId);
            ps.setInt(2, productId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                PreparedStatement upps=c.prepareStatement(update);
                upps.setInt(1, CustomerId);
                upps.setInt(2, productId);
                upps.executeUpdate();
             }
            else{
                PreparedStatement inps=c.prepareStatement(insert);
                inps.setInt(1, CustomerId);
                inps.setInt(2, productId);
                inps.executeUpdate();
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    public void updateCart(int CustomerId, int productId,int quantity){
        String sql="update Cart set Quantity=? where CustomerID=? and ProductID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, quantity);
            ps.setInt(2, CustomerId);
            ps.setInt(3, productId);
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void removeCart(int CustomerId, int productId){
        String sql="delete from Cart where CustomerID=? and ProductID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, CustomerId);
            ps.setInt(2, productId);
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void clearCart(int CustomerId){
        String sql="delete from Cart where CustomerID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, CustomerId);
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

  