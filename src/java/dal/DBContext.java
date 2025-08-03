/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Admin
 */
public class DBContext {
    protected Connection c=null;
    public DBContext(){
        try{
            String url="jdbc:sqlserver://localhost:1433;databaseName=PizzaStoreDB;encrypt=true;trustServerCertificate=true";
            String username="sa";
            String pass="12345";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            c = DriverManager.getConnection(url, username, pass);
        } catch(Exception e){
            e.printStackTrace();
        }
    }      
    
    public void closeConnection(){
        try {
            if(c!=null && !c.isClosed()){
                c.close();
//                System.out.println("Connection closed successfully!");
            }
        } catch (SQLException e) {
        System.out.println("Error closing connection: "+ e.getMessage());
        }
    }
}
