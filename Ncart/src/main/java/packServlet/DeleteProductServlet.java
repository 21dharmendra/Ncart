package packServlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import packDAO.DeleteProductDAO;

@WebServlet("/delete")
public class DeleteProductServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);
		if(session == null)
		{
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
		}else
		{
			String pCode = req.getParameter("Pcode");
			int rowCount = new DeleteProductDAO().deleteProduct(pCode);
			if(rowCount > 0)
			{
				req.setAttribute("msg", "product Deleted!!!");
				req.getRequestDispatcher("DeleteProduct.jsp").forward(req, resp);
			}
		}
	}
}
