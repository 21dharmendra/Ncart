package packDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import packBean.ProductBean;

public class BuyProductServletDAO
{
	ArrayList<ProductBean> al = new ArrayList<>();
	
	public  ArrayList<ProductBean> buyproduct(String pCode)
	{
		try
		{
			Connection con = DBConnection.getcon();
			PreparedStatement pstmt=con.prepareStatement("select * from product where pcode=?");
			pstmt.setString(1, pCode);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next())
			{
				ProductBean pb = new ProductBean();
				pb.setPcode(rs.getString(1));
				pb.setPname(rs.getString(2));
				pb.setPcompany(rs.getString(3));
				pb.setPrice(rs.getString(4));
				pb.setPqty(rs.getString(5));
				al.add(pb);
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return al;
	}
}
