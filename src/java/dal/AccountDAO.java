/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import modal.Account;

/**
 *
 * @author Admin
 */
public class AccountDAO extends DBContext{
    public int register(Account account){
        String sql="INSERT INTO [dbo].[Account]([UserName],[Password],[FullName],[Type])\n" +
                   "     VALUES(?,?,?,?)";
        try{
            PreparedStatement ps=c.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, account.getUsername());
            ps.setString(2, account.getPassword());
            ps.setString(3, account.getFullName());
            ps.setInt(4, account.getType());
            int result=ps.executeUpdate();
            if(result>0){
                try{
                    ResultSet set=ps.getGeneratedKeys();
                    if(set.next()){
                        return set.getInt(1);
                    }
                }
                catch(Exception e){
                    e.printStackTrace();
                }
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return -1;
       
    }
    
    public Account getAccountById(int id){
        String sql="SELECT * FROM Account WHERE AccountID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return new Account(rs.getInt("AccountID"),rs.getString("UserName"), rs.getString("Password"),rs.getString("FullName"),rs.getInt("Type"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    
    public Account getAccountExist(String username){
        String sql="SELECT * FROM Account WHERE UserName=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setString(1,username);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return new Account(rs.getInt("AccountID"),rs.getString("UserName"), rs.getString("Password"),rs.getString("FullName"),rs.getInt("Type"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    
    public Account checkLogin(String username,String password){
        String sql="SELECT * FROM Account WHERE UserName=? and Password=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setString(1,username);
            ps.setString(2,password);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return new Account(rs.getInt("AccountID"),rs.getString("UserName"), rs.getString("Password"),rs.getString("FullName"),rs.getInt("Type"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
