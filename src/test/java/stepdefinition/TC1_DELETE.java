package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC1_DELETE {
	
	private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts/1";
	Response response;
	RequestSpecification request;
	String output;
	
	@Given("when the user is in the URL for DELETE")
	public void when_the_user_is_in_the_URL_for_DELETE() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("User is in the URL");
		RestAssured.baseURI=BASE_URL;
	   
	}

	@When("he sends DELETE request")
	public void he_sends_DELETE_request() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("User sends DELETE request");
		request=RestAssured.given();
		response=request.delete();
	    
	}

	@Then("he gets the response of {int} for DELETE")
	public void he_gets_the_response_of_for_DELETE(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
		output=response.asString();
		System.out.println(output);
		System.out.println(response.getStatusCode());
	  
	}
}
