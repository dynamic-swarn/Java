import java.sql.*;
class Test
{
	public static void main(String[] args) throws Exeception
	{
		Class.forName("oracle.jdbc.OracleDriver);
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
		
	}
}