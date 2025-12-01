package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC1_POST {
	
	private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts";
	Response response;
	RequestSpecification request;
	String output;
	private static final String REQUEST_BODY = 
	        "{"+
	        		"\"title\":\"foo\","+
	        		"\"body\":\"bar\","+
	        		"\"userId\":1"+
	        "}";
	
	@Given("when the user is in the URL for POST")
	public void when_the_user_is_in_the_URL_for_POST() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("User enters URL");
	    RestAssured.baseURI=BASE_URL;
	    request=RestAssured.given()
	    		.contentType(ContentType.JSON)
	    		.body(REQUEST_BODY);
	    
	}

	@When("he sends the POST request")
	public void he_sends_the_POST_request() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("User sends POST request");
		response=request.post();
	   
	}

	@Then("he gets a response of {int} for POST")
	public void he_gets_a_response_of_for_POST(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("He gets a response of "+int1);
		output=response.asString();
		System.out.println(output);
		int statuscode=response.getStatusCode();
		System.out.println(statuscode);
	  
	}
}
