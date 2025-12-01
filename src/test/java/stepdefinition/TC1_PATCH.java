package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC1_PATCH {
	
	private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts/1";
	Response response;
	RequestSpecification request;
	String output;
	
		private static final String REQUEST_BODY=
				"{"+
						"\"title\":\"foofoo\""+
				"}";
	
	@Given("when the user is in the URL for PATCH")
	public void when_the_user_is_in_the_URL_for_PATCH() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("User is in the URL");
		RestAssured.baseURI=BASE_URL;
		
	}

	@When("he sends the PATCH request")
	public void he_sends_the_PATCH_request() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("User sends patch request");
		request=RestAssured.given()
				.contentType(ContentType.JSON)
				.body(REQUEST_BODY);
		response=request.patch();
	}

	@Then("he gets a response of {int} for PATCH")
	public void he_gets_a_response_of_for_PATCH(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
		output=response.asString();
		System.out.println(output);
		System.out.println(response.getStatusCode());
	}
}
