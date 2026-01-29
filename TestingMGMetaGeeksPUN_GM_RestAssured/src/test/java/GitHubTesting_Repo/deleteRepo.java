package GitHubTesting_Repo;

import io.restassured.RestAssured;
import io.restassured.response.Response;
 
public class deleteRepo {
	public static void main(String args[]) {
		 RestAssured.baseURI="https://api.github.com";
		String token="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";
		String Body= "{\"name\":\"restassured-demo_repo100\",\"private\":false}";
		Response response =RestAssured  
				.given().relaxedHTTPSValidation().header("Authorization","Bearer "+token)
				.when()
				.header("Accept","Application/vnd.github+json")
				.body(Body)
				.delete("/user/repos");
		
		int statusCode =response.statusCode();
		System.out.println(statusCode);
}
}