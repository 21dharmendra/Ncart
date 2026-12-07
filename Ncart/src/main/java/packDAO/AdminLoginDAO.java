package packDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import packBean.AdminBean;

public class AdminLoginDAO 
{
	public AdminBean checklogin(String username, String password)
	{
		AdminBean ab = null;
		
		try
		{
			
			Connection con = DBConnection.getcon();
			PreparedStatement pstmt=con.prepareStatement("select * from admin where uname=? and pword=?");
			pstmt.setString(1, username.trim());
			pstmt.setString(2, password.trim());
			
			ResultSet rs=pstmt.executeQuery();
			
			if(rs.next())
			{
				ab = new AdminBean();
				
				ab.setUname(rs.getString(1));
				ab.setPwd(rs.getString(2));
				ab.setFname(rs.getString(3));
				ab.setLname(rs.getString(4));
				ab.setAddr(rs.getString(5));
				ab.setMid(rs.getString(6));
				ab.setPhno(rs.getString(7));
				
			}
			/**/
			 
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return ab;
	}
}
