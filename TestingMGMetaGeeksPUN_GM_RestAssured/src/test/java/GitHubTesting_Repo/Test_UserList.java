package GitHubTesting_Repo;
import io.restassured.RestAssured;
public class Test_UserList {
	public static void main(String[] args) {
		RestAssured.baseURI = "https://api.github.com";
		String token = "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";
		
		String ep2="/users/Harshithanallasivam/repos";
		
		String res = RestAssured
				.given().relaxedHTTPSValidation() 
				.header("Authorization", "Bearer "+ token).get(ep2).statusLine();
		int code = RestAssured
				.given().relaxedHTTPSValidation() 
				.header("Authorization", "Bearer "+ token).get(ep2).statusCode();
		String StatusBody = RestAssured
				.given().relaxedHTTPSValidation() 
				.header("Authorization", "Bearer "+ token).get(ep2).getBody().asPrettyString();
		System.out.println(res);
		System.out.println(code);
		System.out.println(StatusBody);
	}

}