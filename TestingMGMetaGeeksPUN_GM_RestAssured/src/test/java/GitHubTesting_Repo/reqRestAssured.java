package GitHubTesting_Repo;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class reqRestAssured {
	public static void main(String args[])throws InterruptedException{
		RestAssured.baseURI="https://reqres.in";
	    String Endp ="/api/users";
	    String apiKey ="resqres-free-v1";
	    Response response = RestAssured
	    		.given().relaxedHTTPSValidation().auth().oauth2(apiKey)
	    		.when() 
	    		.get(Endp)
	    		.then()
	    		.extract()
	    		.response();
	    
	    int score = response.statusCode();
	    System.out.println("The status code is: "+" "+score);
	    
	    String statusLine =response.statusLine();
//	    int statusCode =response.getStatusCode();
//	    String statusLine1 =response.getStatusLine();
	    
	    String bodyData = response.getBody().asPrettyString();
	    System.out.println(statusLine);
	    System.out.println(bodyData);
	    //System.out.println(statusCode);
	}
}
