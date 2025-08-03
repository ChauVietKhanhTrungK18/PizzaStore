/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import modal.Customer;

/**
 *
 * @author Admin
 */
public class CustomerDAO extends DBContext{
    public boolean createCustomer(Customer customer){
        String sql="INSERT INTO [dbo].[Customers]([AccountID],[ContactName],[Address],[Phone])\n" +
                   "     VALUES(?,?,?,?)";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1,customer.getAccountId());
            ps.setString(2, customer.getContactName());
            ps.setString(3, customer.getAddress());
            ps.setString(4, customer.getPhone());
            return ps.executeUpdate()>0;
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public int getCustomerId(int AccountId){
        String sql="select CustomerID from Customers where AccountID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1,AccountId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return rs.getInt("CustomerID");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return -1;
    }
    public String getAddress(int customerId){
        String sql="select * from Customers where CustomerID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, customerId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return rs.getString("Address");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
