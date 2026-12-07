package packServlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import packBean.CustomerBean;
import packDAO.CustomerRegisterDAO;

@WebServlet("/reg")
public class CustomerRegisterServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		CustomerBean cb = new CustomerBean();
		
		cb.setUname(req.getParameter("cname"));
		cb.setPwd(req.getParameter("cpwd"));
		cb.setFname(req.getParameter("cfname"));
		cb.setLname(req.getParameter("clname"));
		cb.setAddr(req.getParameter("caddr"));
		cb.setMid(req.getParameter("cmid"));
		cb.setPhno(req.getParameter("cmob"));
		
		int rowCount = new CustomerRegisterDAO().insertData(cb);
		if(rowCount==0)
		{
			throw new RuntimeException("Registration Failed!!!");
		}
		else
		{
		//	req.setAttribute("msg", "Registration successful");
			req.getRequestDispatcher("CustomerLogin.html").forward(req, resp);
		}
	}
}
