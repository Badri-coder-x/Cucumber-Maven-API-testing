package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC1_PUT {
	
	private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts/1";
	Response response;
	RequestSpecification request;
	String output;
	private static final String REQUEST_BODY=
			"{"+
				"\"id\":1,"+
				"\"title\":\"foo\","+
				"\"body\":\"bar\","+
				"\"userId\":1"+
			"}";
	
	@Given("when the user is in the URL for PUT")
	public void when_the_user_is_in_the_URL_for_PUT() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("User is in the URL");
		RestAssured.baseURI=BASE_URL;
	  
	}

	@When("he sends PUT request")
	public void he_sends_PUT_request() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("He sends PUT request");
		request=RestAssured.given()
				.contentType(ContentType.JSON)
				.body(REQUEST_BODY);
		response=request.put();
	  
	}

	@Then("he gets a response of {int} for PUT")
	public void he_gets_a_response_of_for_PUT(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
		output=response.asString();
		System.out.println(output);
		System.out.println(response.getStatusCode());
	   
	}
}
