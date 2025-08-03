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
import modal.Category;
import modal.Supplier;

/**
 *
 * @author Admin
 */
public class SupplierDAO extends DBContext{
    public List<Supplier> listAllSuppliers(){
        List<Supplier> list=new  ArrayList<>();
        String sql="select * from Suppliers";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                list.add(new Supplier(rs.getInt("SupplierID"), rs.getString("CompanyName"), rs.getString("Address"),rs.getString("Phone")));
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }

    public Supplier getSupplierById(int id){
        String sql="select * from Suppliers where SupplierID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
               return new Supplier(rs.getInt("SupplierID"), rs.getString("CompanyName"), rs.getString("Address"), rs.getString("Phone"));
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
