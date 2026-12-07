package packServlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import packBean.ProductBean;
import packDAO.ViewProductDAO;

@WebServlet("/View1")
public class ViewProductServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		HttpSession session = req.getSession(false);
		if(session == null)
		{
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}
		else 
		{
			//resp.sendRedirect("https://www.google.com/");
			ArrayList<ProductBean> al = new ViewProductDAO().retriveProduct();
			session.setAttribute("productList", al);
			req.getRequestDispatcher("ViewProduct.jsp").forward(req, resp);
			/**/
		}
	}
}
