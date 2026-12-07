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
import packDAO.UpdatedCustomerProductDAO;

@WebServlet("/up")
public class UpdatedCustomerProductServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);
		if(session == null)
		{
			req.getRequestDispatcher("CustomerLogin.html").forward(req, resp);
		}
		else
		{
			String Pcode = req.getParameter("pcode");
			ProductBean pb = null;
			ArrayList<ProductBean> al = (ArrayList<ProductBean>)session.getAttribute("custprodlist");
			Iterator<ProductBean> i = al.iterator();
			 while(i.hasNext())
			 {
				 pb = i.next();
				 if(Pcode.equals(pb.getPcode()))
				 {
					 break;
				 }
			 }
			 pb.setPqty(req.getParameter("req"));
			 int rowCount = new UpdatedCustomerProductDAO().updateProduct(pb);
			 if(rowCount>0)
			 {
				 req.getRequestDispatcher("OrderConfirmed.jsp").forward(req, resp);
			 }
		}
	}
}
