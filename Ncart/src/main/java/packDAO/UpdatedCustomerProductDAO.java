package packDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import packBean.ProductBean;

public class UpdatedCustomerProductDAO 
{
	public int updateProduct(ProductBean pb)
	{
		int rowCount = 0;
		try
		{
			Connection con = DBConnection.getcon();
			PreparedStatement pstmt=con.prepareStatement("update product set pqty=pqty-? where pcode=?");
			
			pstmt.setString(1, pb.getPqty());
			pstmt.setString(2, pb.getPcode());
			
			rowCount = pstmt.executeUpdate();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
