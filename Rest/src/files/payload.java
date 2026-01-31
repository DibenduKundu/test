package files;

public class payload {

	public static String AddPlace(String isbn, String aisle) {
		
		
		return "{\r\n"
				+ "    \"name\": \"Dibendu\",\r\n"
				+ "    \"isbn\": \""+isbn+"\",\r\n"
				+ "    \"aisle\": \""+aisle+"\",\r\n"
				+ "    \"author\": \"me\"\r\n"
				+ "}";

	}
	
	
	public static String paper() {
		return "{\r\n"
				+ "\"dashboard\": {\r\n"
				+ "\"purchaseAmount\": 289,\r\n"
				+ "\"website\": \"dibendu.com\"\r\n"
				+ "},\r\n"
				+ "\"courses\":[\r\n"
				+ "{\r\n"
				+ "\"tittle\": \"test1\",\r\n"
				+ "\"price\": 10,\r\n"
				+ "\"copies\": 9\r\n"
				+ "},\r\n"
				+ "{\r\n"
				+ "\"tittle\": \"test2\",\r\n"
				+ "\"price\": 11,\r\n"
				+ "\"copies\": 3\r\n"
				+ "},\r\n"
				+ "{\r\n"
				+ "\"tittle\": \"test3\",\r\n"
				+ "\"price\": 166,\r\n"
				+ "\"copies\": 1\r\n"
				+ "}\r\n"
				+ "]\r\n"
				+ "}";
	}

}
