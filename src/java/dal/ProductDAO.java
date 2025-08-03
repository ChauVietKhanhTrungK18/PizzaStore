/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modal.Product;

/**
 *
 * @author Admin
 */
public class ProductDAO extends DBContext{
    public List<Product> listAllProducts() {
        List<Product> list=new ArrayList<>();
        String sql="select p.*,c.CategoryName from Products p join Categories c on p.CategoryID=c.CategoryID";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                list.add(new Product(rs.getInt("ProductID"), rs.getString("ProductName"), rs.getInt("SupplierID"), rs.getInt("CategoryID"), rs.getInt("QuantityPerUnit"),rs.getDouble("UnitPrice"), rs.getString("ProductImage"), rs.getString("Description"), rs.getString("CategoryName")));
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
    
    public Product getProductById(int id) {
        String sql="select p.*,c.CategoryName from Products p join Categories c on p.CategoryID=c.CategoryID where p.ProductID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                return new Product(rs.getInt("ProductID"), rs.getString("ProductName"), rs.getInt("SupplierID"), rs.getInt("CategoryID"), rs.getInt("QuantityPerUnit"),rs.getDouble("UnitPrice"), rs.getString("ProductImage"), rs.getString("Description"),rs.getString("CategoryName"));
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return null;

    }

    public boolean addProduct(Product pr){
        String sql="INSERT INTO [dbo].[Products]  VALUES (?,?,?,?,?,?,?)";
        try{
             PreparedStatement ps=c.prepareStatement(sql);
             ps.setString(1,pr.getName());
             ps.setInt(2, pr.getSupplierId());
             ps.setInt(3, pr.getCategoryId());
             ps.setInt(4, pr.getQuantityPerUnit());
             ps.setDouble(5, pr.getUnitPrice());
             ps.setString(6, pr.getProductImage());
             ps.setString(7, pr.getDescription());
             return ps.executeUpdate()>0;
            
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    public boolean updateProduct(Product pr){
        String sql="UPDATE [dbo].[Products]\n" +
"   SET [ProductName] = ?,[SupplierID] = ?,[CategoryID] = ?,[QuantityPerUnit] = ? ,[UnitPrice] = ?,[ProductImage] = ?,[Description] = ? \n" +
"   WHERE ProductID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
             ps.setString(1,pr.getName());
             ps.setInt(2, pr.getSupplierId());
             ps.setInt(3, pr.getCategoryId());
             ps.setInt(4, pr.getQuantityPerUnit());
             ps.setDouble(5, pr.getUnitPrice());
             ps.setString(6, pr.getProductImage());
             ps.setString(7, pr.getDescription());
             ps.setInt(8, pr.getId());
             return ps.executeUpdate()>0;
            
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    public boolean removeProduct(int id){
        String sql="DELETE FROM [dbo].[Products]\n" +
"      WHERE ProductID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate()>0;
            
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    public List<Product> searchProduct(String keyword) {
        List<Product> list=new ArrayList<>();
        String sql="select * from Products where lower(ProductName) like lower(?) or ProductID=? or UnitPrice=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setString(1,"%"+keyword+"%");
            
            try{
                int id=Integer.parseInt(keyword);
                ps.setInt(2, id);
            }
            catch(NumberFormatException n){
                ps.setInt(2, -1);
            }
            
            try{
                double price=Double.parseDouble(keyword);
                ps.setDouble(3, price);
            }catch(NumberFormatException n){
                ps.setDouble(3, -1);
            }
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                    list.add(new Product(rs.getInt("ProductID"), rs.getString("ProductName"), rs.getInt("SupplierID"), rs.getInt("CategoryID"), rs.getInt("QuantityPerUnit"),rs.getDouble("UnitPrice"), rs.getString("ProductImage"), rs.getString("Description"), ""));
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
    
    public List<Product> getProductByCategory(int id) {
        List<Product> list=new ArrayList<>();
        String sql="select * from Products where CategoryID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                list.add(new Product(rs.getInt("ProductID"), rs.getString("ProductName"), rs.getInt("SupplierID"), rs.getInt("CategoryID"), rs.getInt("QuantityPerUnit"),rs.getDouble("UnitPrice"), rs.getString("ProductImage"), rs.getString("Description"), ""));
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
    
}
