package files;

import io.restassured.path.json.JsonPath;

public class ReuseableMethod {
	
	public static JsonPath rawtojson(String responce)
	{
		JsonPath js = new JsonPath(responce);
		
		return js;
	}
	
}
