package packDAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	private static Connection con = null;
	static 
	{
		try
		{
			Class.forName(DBInfo.Driver);
			con = DriverManager.getConnection(DBInfo.DBurl,DBInfo.DBname,DBInfo.DBpwd);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static Connection getcon()
	{
		return con;
	}
}
