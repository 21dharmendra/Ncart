package packServlet;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import packBean.AdminBean;
import packDAO.AdminLoginDAO;

@WebServlet("/log")
public class AdminLoginServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		
		AdminBean ab = new AdminLoginDAO().checklogin(req.getParameter("uname"),req.getParameter("pwd"));
		if(ab==null)
		{
			req.setAttribute("msg", "Invalid Credentials");
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}
		else
		{
			HttpSession session = req.getSession();
			session.setAttribute("abean", ab);
			req.getRequestDispatcher("AdminHome.jsp").forward(req, resp);
		}
	
	}
}
