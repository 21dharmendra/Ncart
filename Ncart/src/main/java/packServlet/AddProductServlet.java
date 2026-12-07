package packServlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import packBean.ProductBean;
import packDAO.AddProductDAO;

@WebServlet("/addp")
public class AddProductServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		try 
		{
			HttpSession session = req.getSession(false);
			if(session == null)
			{
				req.getRequestDispatcher("AdminHome.jsp").forward(req, resp);
			}
			else
			{
				ProductBean pb = new ProductBean();
				
				pb.setPcode(req.getParameter("pcode"));
				pb.setPname(req.getParameter("pname"));
				pb.setPcompany(req.getParameter("pcompany"));
				pb.setPrice(req.getParameter("price"));
				pb.setPqty(req.getParameter("pqty"));
				
				int rowCount = new AddProductDAO().addProduct(pb);
				
				if(rowCount>0)
				{
					req.setAttribute("msg", "Producted Added successfully!!!");
					req.getRequestDispatcher("AddProduct.jsp").forward(req, resp);
				}/*else
				{
					throw new RuntimeException("Producted not added");
					//req.setAttribute("msg", "Product insertion failed!!!");
					//req.getRequestDispatcher("AddProduct.jsp").forward(req, resp);
				}/**/
			}
		}catch(Exception e)
		{
			req.setAttribute("msg","Duplicate Ids are not Allowed!!!");
			req.getRequestDispatcher("Error.jsp").forward(req, resp);
		}
	}

}