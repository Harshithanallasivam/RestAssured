package withmethod;
import io.restassured.RestAssured;
 
public class reqrestassured {
	
	String token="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";
	String ep2= "/users/Harshithanallasivam/repos";
		
		
      public String FetchStatusLine() {
    	  RestAssured.baseURI="https://api.github.com";
    	  String res = RestAssured
					.given().relaxedHTTPSValidation()
					.header("Authorization","Bearer"+token).get(ep2).statusLine();
		return res;
}
      public int StatusCode() {
    	  RestAssured.baseURI="https://api.github.com";
    	  int scode = RestAssured
					.given().relaxedHTTPSValidation()
					.header("Authorization","Bearer"+token).get(ep2).statusCode();
		return scode;
      }
      public String statusBody() {
    	  String statusBody = RestAssured
					.given().relaxedHTTPSValidation()
					.header("Authorization","Bearer"+token).get(ep2).getBody().asPrettyString();
		return statusBody;
      }
      
      
}