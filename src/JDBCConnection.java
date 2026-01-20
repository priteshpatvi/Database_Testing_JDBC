import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;



public class JDBCConnection {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
		String host="localhost";
		String port="3306";
		
		Connection con=DriverManager.getConnection("jdbc:mysql://" +host+":" + port+"/JConnectTesting", "root", "Ashish@9021509947");
		
		Statement s=con.createStatement();
		
		ResultSet rs=s.executeQuery("select * from credentials where scenario='zerocard';");
		
		while(rs.next()) {
			//WebDriver driver = new FirefoxDriver();      			// any driver
			//driver.get("https://login.salesforce.com");     any login site
			//driver.findElement(By.id="locator").sendKeys(rs.getString("username"));
			//driver.findElement(By.id="locator").sendKeys(rs.getString("password"));				FOR TEST CASE WE USE LIKE THAT
			
			
			System.out.println(rs.getString("username"));
			System.out.println(rs.getString("password"));
			
		}
		

	}

}
