package seleniumTest;

import java.sql.Connection;        
import java.sql.DriverManager;     
import java.sql.ResultSet;       
import java.sql.Statement;        
import java.sql.SQLException;     
import org.testng.annotations.DataProvider;

public class DatabaseTest {
	
	@DataProvider(name="DatabaseData")
	public Object[][] getDbData() throws Exception {
	    
		Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/jaswith", "root", "1234");
	   
	    Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
	    ResultSet rs = stmt.executeQuery("SELECT username, password, expected_result FROM login_data");

	
	    rs.last();
	    int rowCount = rs.getRow();
	    rs.beforeFirst();
	    int colCount = 3; 

	    Object[][] data = new Object[rowCount][colCount];

	    int i = 0;
	    while(rs.next()) {
	        data[i][0] = rs.getString("username");
	        data[i][1] = rs.getString("password");
	        data[i][2] = rs.getString("expected_result");
	        i++;
	    }
	    
	    con.close();
	    return data;
	}

}
