
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modal.Category;


public class CategoryDAO extends DBContext{
    public List<Category> listAllCategories(){
        List<Category> list=new  ArrayList<>();
        String sql="select * from Categories";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                list.add(new Category(rs.getInt("CategoryID"), rs.getString("CategoryName"), rs.getString("Description")));
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
    public Category getCategoryById(int id){
        String sql="select * from Categories where CategoryID=?";
        try{
            PreparedStatement ps=c.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
               return new Category(rs.getInt("CategoryID"), rs.getString("CategoryName"), rs.getString("Description"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
