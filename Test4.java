import java.sql.*;
class Test
{
	public static void main(String[] args) throws Exception 
	{
		Class.forName("oracle.jdbc.driver.OracleDriver");

		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe" , "soma2", "soma2" );

		if(con != null)
		{
			System.out.println("Connected !");
			String sql = "Select * from students";
			
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(sql);
			while(res.next()){
				System.out.println(res.getInt("roll") + " " + res.getString("name") + " " + res.getInt("age"));
			}
		}
		else
		{
			System.out.println("Not Connected !");
		}
	}
}