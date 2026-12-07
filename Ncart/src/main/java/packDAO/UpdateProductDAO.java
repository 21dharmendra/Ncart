package packDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import packBean.ProductBean;

public class UpdateProductDAO 
{
	public int updateProduct(ProductBean pb)
	{
		int rowCount = 0;
		try 
		{
			Connection con = DBConnection.getcon();
			PreparedStatement pstmt=con.prepareStatement("update product set pprice=?, pqty=? where pcode=?");
		
			pstmt.setString(1,pb.getPrice());
			pstmt.setString(2, pb.getPqty());
			pstmt.setString(3, pb.getPcode());
			
			rowCount = pstmt.executeUpdate();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
