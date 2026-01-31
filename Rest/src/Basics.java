import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.ReuseableMethod;
import files.payload;

public class Basics {

	
		@Test(dataProvider="Bookdata")
		public void addBook(String isbn, String aisle) 
		{
			RestAssured.baseURI="http://216.10.245.166/";
			String responce= given().header("Content-Type","application/json").body(payload.AddPlace(isbn, aisle)).
			when().post("/Library/Addbook.php").then().log().all().assertThat().statusCode(200).
			extract().response().asString();
			
			JsonPath js1=ReuseableMethod.rawtojson(responce);
			String id = js1.get("ID");
			System.out.println(id);
		}
		
		
		
		
		@DataProvider (name="Bookdata")
		public Object[][] getData()
		{
			return new Object[][] {{"adad","898"},{"adadf","352"}};
		}

	
}