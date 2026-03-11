package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.st_info;

public class studentDao {

  Connection cn = null;
  
  public studentDao(){
	  
	  try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","root");
	  } catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	  }
	    
	  }
	  
  public int addStudent(st_info st) {
	  int i = 0;
	  	
	  try {
		PreparedStatement ps = cn.prepareStatement("insert into st_info values(?,?,?,?,?,?)");
		ps.setInt(1, 0);
		ps.setString(2, st.getName());
		ps.setString(3, st.getEmail());
		ps.setString(4, st.getContact());
		ps.setInt(5, Integer.parseInt (st.getAge()));
		ps.setString(6, st.getLoaction());
		i = ps.executeUpdate();
		
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  
	return i;
	  
}
      
      public ArrayList<st_info> viewStudents()
      {
    	  ArrayList<st_info>  al = new ArrayList<st_info>();
    	  try {
			PreparedStatement  ps = cn.prepareStatement("select * from st_info");
			
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				
			    st_info  st = new st_info();
				st.setId(rs.getInt(1));
				st.setName(rs.getString(2));
				st.setEmail(rs.getString(3));
				st.setContact(rs.getString(4));	
				st.setAge(rs.getString(5));
				st.setLoaction(rs.getString(6));
				al.add(st);
			}
			
		  } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		  }
    	  
    	  return  al;
      }
      
      public int deleteStudent(int id)
      {
    	  int i = 0;
    	  try {
			PreparedStatement ps =  cn.prepareStatement("delete from st_info where id=?");
			ps.setInt(1, id);
			i = ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  return i;
      }

	  public st_info getst_infoById(int eid) {
		  st_info st = new st_info( );
		  try {
			PreparedStatement ps = cn.prepareStatement("select * from st_info where id = ?");
			ps.setInt(1, eid);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next())
			{
				st.setId(rs.getInt(1));
				st.setName(rs.getString(2));
				st.setEmail(rs.getString(3));
				st.setContact(rs.getString(4));
				st.setAge(rs.getString(5));
				st.setLoaction(rs.getString(6));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
		  return st;
	  }
  

	  

	  public int updatest_info(st_info st) {
		  int i = 0;
		  try {
			PreparedStatement ps = cn.prepareStatement("update st_info set name=?, email=?, contect=?, age=?, location=?  where id = ?");
			ps.setString(i, st.getName());
			ps.setString(2, st.getEmail() );
			ps.setString(3, st.getContact());
			ps.setString(4, st.getAge());
			ps.setString(5, st.getLoaction());
			ps.setInt(6, st.getId());
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	  }
  
  
}