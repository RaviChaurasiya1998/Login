package test1;

public class RestAssure {
	public static void main(String[]args) {
		RestAssureured.baseURI="https://www.engineerdiaries.com";
		String  response=given()
				.header("Connection","keep-alive")
	}

}
