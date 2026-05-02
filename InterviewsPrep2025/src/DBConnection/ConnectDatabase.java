package DBConnection;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectDatabase 
{
	public static void main(String args[])
	{
		Connection conn = null;
		try
		{
			String URL = "jdbc:sqlserver://localhost:1433;databaseName=TestSQL;encrypt=true;trustServerCertificate=true;integratedSecurity=true;";
//			String UserName = "myuser";
//			String Password = "Shubham1197";
			
			conn = DriverManager.getConnection(URL);
			if(conn!=null)
			{
//				DatabaseMetaData metadata = (DatabaseMetaData) conn.getMetaData();
//				System.out.println("Product Name: " + metadata.getDatabaseProductName());
//				System.out.println("Product Version: " + metadata.getDatabaseProductVersion());
				
				String Query = "select * from TestInput";
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(Query);
				int id=0;String FirstName="",LastName="";
				while (rs.next()) 
				{
	                id = rs.getInt("SrNo");
	                FirstName = rs.getString("FirstName");
	                LastName = rs.getString("LastName");

	                System.out.println("SrNo: " + id + ", FirstName: " + FirstName + ", LastName: " + LastName);
	                //System.out.println("=======================================");
	            }
			
				String Query2 = "Insert into TestInput (FirstName, LastName) "
						+ " values ('Nutan','Pathak')";
				Statement st2 = conn.createStatement();
				int rs2 = st2.executeUpdate(Query2);
				
				String Query3 = "Update TestInput Set FirstName='Dipak' where SrNo='6'";
				Statement st3 = conn.createStatement();
				int rs3 = st3.executeUpdate(Query3); 
				
				String Query4 = "select * from TestInput";
				Statement st4 = conn.createStatement();
				ResultSet rs4 = st.executeQuery(Query4);
				while (rs4.next()) 
				{
	                id = rs4.getInt("SrNo");
	                FirstName = rs4.getString("FirstName");
	                LastName = rs4.getString("LastName");

	                System.out.println("SrNo: " + id + ", FirstName: " + FirstName + ", LastName: " + LastName);
	            }
			}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		finally
		{
			try
			{
				if(conn != null && !conn.isClosed())
				{
					conn.close();
				}
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
		}
	}
}
