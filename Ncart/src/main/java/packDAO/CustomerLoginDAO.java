package packDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import packBean.CustomerBean;

public class CustomerLoginDAO 
{
	public CustomerBean checkLogin(String username, String password)
	{
		CustomerBean cb = null;
		try 
		{
			Connection con = DBConnection.getcon();
			PreparedStatement pstmt=con.prepareStatement("select * from customer where uname=? and pword=?");
			
			pstmt.setString(1, username);
			pstmt.setString(2, password);
			
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next()) 
			{
				cb = new CustomerBean();
				cb.setUname(rs.getString(1));
				cb.setPwd(rs.getString(2));
				cb.setFname(rs.getString(3));
				cb.setLname(rs.getString(4));
				cb.setAddr(rs.getString(5));
				cb.setMid(rs.getString(6));
				cb.setPhno(rs.getString(7));
			}
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return cb;
	}
}
