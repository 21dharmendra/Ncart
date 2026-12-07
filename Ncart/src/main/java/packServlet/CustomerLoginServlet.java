package packServlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import packBean.CustomerBean;
import packDAO.CustomerLoginDAO;

@WebServlet("/clog")
public class CustomerLoginServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		CustomerBean cb = new CustomerLoginDAO().checkLogin(req.getParameter("cname"), req.getParameter("cpwd"));
		if(cb == null)
		{
			req.setAttribute("msg", "Invalid Credentials");
			req.getRequestDispatcher("CustomerLogin.html").forward(req, resp);
		}
		else
		{
			HttpSession session = req.getSession();
			session.setAttribute("cbean", cb);
			req.getRequestDispatcher("CustomerHome.jsp").forward(req, resp);
		}
	}
}
