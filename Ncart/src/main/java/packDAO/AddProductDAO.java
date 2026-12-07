package packDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import packBean.ProductBean;

public class AddProductDAO 
{
	public int addProduct(ProductBean pb) throws Exception
	{
		int rowCount = 0;
		try
		{
			Connection con=DBConnection.getcon();
			PreparedStatement pstmt=con.prepareStatement("insert into product values(?,?,?,?,?)");
			pstmt.setString(1, pb.getPcode());
			pstmt.setString(2, pb.getPname());
			pstmt.setString(3, pb.getPcompany());
			pstmt.setString(4, pb.getPrice());
			pstmt.setString(5, pb.getPqty());
			
			rowCount = pstmt.executeUpdate();
		}catch(Exception e)
		{
			
			//e.printStackTrace();
			throw e;
		}
		return rowCount;
	}
}
