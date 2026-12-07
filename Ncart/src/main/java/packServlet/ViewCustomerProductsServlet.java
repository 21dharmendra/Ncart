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
import packDAO.ViewCustomerProductDAO;

@WebServlet("/View2")
public class ViewCustomerProductsServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);
		if(session == null)
		{
			req.getRequestDispatcher("CustomerLogin.html").forward(req, resp);
		}
		else
		{
			ArrayList<ProductBean> al = new ViewCustomerProductDAO().retrieveProductData();
			session.setAttribute("custprodlist", al);
			req.getRequestDispatcher("CustomerViewProduct.jsp").forward(req, resp);
		}
	}
}
