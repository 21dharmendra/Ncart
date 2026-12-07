package packDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import packBean.CustomerBean;

public class CustomerRegisterDAO 
{
	public int insertData(CustomerBean cb)
	{
		int rowCount = 0;
		try
		{
			Connection con = DBConnection.getcon();
			PreparedStatement pstmt=con.prepareStatement("insert into customer values(?,?,?,?,?,?,?)");
			
			pstmt.setString(1, cb.getUname());
			pstmt.setString(2, cb.getPwd());
			pstmt.setString(3, cb.getFname());
			pstmt.setString(4, cb.getLname());
			pstmt.setString(5, cb.getAddr());
			pstmt.setString(6, cb.getMid());
			pstmt.setString(7, cb.getPhno());
			
			rowCount = pstmt.executeUpdate();
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
