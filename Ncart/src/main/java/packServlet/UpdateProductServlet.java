package packServlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import packBean.ProductBean;
import packDAO.UpdateProductDAO;

@WebServlet("/update")
public class UpdateProductServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		HttpSession session = req.getSession(false);
		if(session == null)
		{
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}else
		{
			String pCode = req.getParameter("pcode");
			ProductBean pb = null;
			ArrayList<ProductBean> al = (ArrayList<ProductBean>)session.getAttribute("productList");
			Iterator<ProductBean> i=al.iterator();
			while(i.hasNext())
			{
				pb=i.next();
				if(pCode.equals(pb.getPcode()))
				{
					break;
				}
			}
			pb.setPrice(req.getParameter("pPrice"));
			pb.setPqty(req.getParameter("pQty"));
			int rowCount = new UpdateProductDAO().updateProduct(pb);
			if(rowCount>0)
			{
				req.setAttribute("msg", "Product Data Updated!!!");
				req.getRequestDispatcher("UpdateProduct.jsp").forward(req, resp);
				//req.getRequestDispatcher("OrderConfirmed.jsp").forward(req, resp);
			}
		}
	}
}
