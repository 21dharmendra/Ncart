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
import packDAO.BuyProductServletDAO;

@WebServlet("/Buy")
public class BuyProductServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		HttpSession session = req.getSession(false);
		if(session == null)
		{
			req.getRequestDispatcher("CustomerLogin.html").forward(req, resp);
		}
		else
		{
			String pCode = req.getParameter("pCode");
			ProductBean pb = null;
			ArrayList<ProductBean> al = new BuyProductServletDAO().buyproduct(pCode);
			Iterator<ProductBean> i =al.iterator();
			while(i.hasNext())
			{
				pb = i.next();
				if(pCode.equals(pb.getPcode()))
				{
					break;
				}
			}
			session.setAttribute("pl", pb);
			req.getRequestDispatcher("BuyProduct.jsp").forward(req, resp);
		}
	}
}