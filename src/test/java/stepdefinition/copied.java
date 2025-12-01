package stepdefinition;

public class copied {

//	GET
//
//	package stepdefinition;
//
//	import io.cucumber.java.en.Given;
//	import io.cucumber.java.en.Then;
//	import io.cucumber.java.en.When;
//	import io.restassured.RestAssured;
//	import io.restassured.response.Response;
//	import io.restassured.specification.RequestSpecification;
//
//	public class tc1_get {
//		private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts/1";
//		Response response;
//		RequestSpecification request;
//		String output;
//	@Given("the user is in the URL https:\\/\\/jsonplaceholder.typicode.com\\/posts\\/{int}")
//	public void the_user_is_in_the_URL_https_jsonplaceholder_typicode_com_posts(Integer int1) {
//	    System.out.println("User is in the URL page");
//	    RestAssured.baseURI=BASE_URL;
//	}
//
//	@When("he send the get request")
//	public void he_send_the_get_request() {
//	    System.out.println("User sends the GET request");
//	    request=RestAssured.given();
//	    response=request.get(BASE_URL);
//	}
//
//	@Then("he gets the response of {int}")
//	public void he_gets_the_response_of(Integer int1) {
//		System.out.println("He gets a response of "+int1);
//		output=response.asString();
//		System.out.println(output);
//		int statuscode=response.getStatusCode();
//		System.out.println(statuscode);
//	    
//	}
//
//	}
//
//	POST
//
//	package stepdefinition;
//
//	import io.cucumber.java.en.Given;
//	import io.cucumber.java.en.Then;
//	import io.cucumber.java.en.When;
//	import io.restassured.RestAssured;
//	import io.restassured.http.ContentType;
//	import io.restassured.response.Response;
//	import io.restassured.specification.RequestSpecification;
//
//	public class tc2_post {
//		private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts";
//		Response response;
//		RequestSpecification request;
//		String output;
//		private static final String REQUEST_BODY = 
//		        "{"+
//		        		"\"title\":\"foo\","+
//		        		"\"body\":\"bar\","+
//		        		"\"userId\":1"+
//		        "}";
//		        		
//
//	@Given("The user is in the URL https:\\/\\/jsonplaceholder.typicode.com\\/posts")
//	public void the_user_is_in_the_URL_https_jsonplaceholder_typicode_com_posts() {
//		System.out.println("User enters URL");
//	    RestAssured.baseURI=BASE_URL;
//	    request=RestAssured.given()
//	    		.contentType(ContentType.JSON)
//	    		.body(REQUEST_BODY);
//	}
//
//	@When("he sends a POST request")
//	public void he_sends_a_POST_request() {
//		System.out.println("User sends POST request");
//		response=request.post();
//	    
//	}
//
//	@Then("he gets a status code of {int}")
//	public void he_gets_a_status_code_of(Integer int1) {
//		System.out.println("He gets a response of "+int1);
//		output=response.asString();
//		System.out.println(output);
//		int statuscode=response.getStatusCode();
//		System.out.println(statuscode);
//	    
//	}
//	}
//
//
//	PUT
//
//	package stepdefinition;
//
//	import io.cucumber.java.en.Given;
//	import io.cucumber.java.en.Then;
//	import io.cucumber.java.en.When;
//	import io.restassured.RestAssured;
//	import io.restassured.http.ContentType;
//	import io.restassured.response.Response;
//	import io.restassured.specification.RequestSpecification;
//
//	public class tc3_put {
//		private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts/1";
//		Response response;
//		RequestSpecification request;
//		String output;
//		private static final String REQUEST_BODY=
//				"{"+
//					"\"id\":1,"+
//					"\"title\":\"foo\","+
//					"\"body\":\"bar\","+
//					"\"userId\":1"+
//				"}";
//					
//	@Given("the user is in the URL https:\\/\\/jsonplaceholder.typicode.com\\/posts")
//	public void the_user_is_in_the_URL_https_jsonplaceholder_typicode_com_posts() {
//		System.out.println("User is in the URL");
//		RestAssured.baseURI=BASE_URL;
//	}
//
//	@When("he sends PUT request")
//	public void he_sends_PUT_request() {
//		System.out.println("He sends PUT request");
//		request=RestAssured.given()
//				.contentType(ContentType.JSON)
//				.body(REQUEST_BODY);
//		response=request.put();
//	}
//
//	@Then("he recieves a status code of {int}")
//	public void he_recieves_a_status_code_of(Integer int1) {
//		output=response.asString();
//		System.out.println(output);
//		System.out.println(response.getStatusCode());
//		
//	   
//	}
//
//		
//	}
//
//
//	PATCH
//
//	package stepdefinition;
//
//	import io.cucumber.java.en.Given;
//	import io.cucumber.java.en.Then;
//	import io.cucumber.java.en.When;
//	import io.restassured.RestAssured;
//	import io.restassured.http.ContentType;
//	import io.restassured.response.Response;
//	import io.restassured.specification.RequestSpecification;
//
//	public class tc4_patch {
//		private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts/1";
//		Response response;
//		RequestSpecification request;
//		String output;
//		
//		private static final String REQUEST_BODY=
//				"{"+
//						"\"title\":\"foofoo\""+
//				"}";
//
//	@Given("The user is in the URL for patch which is https:\\/\\/jsonplaceholder.typicode.com\\/posts\\/{int}")
//	public void the_user_is_in_the_URL_for_patch_which_is_https_jsonplaceholder_typicode_com_posts(Integer int1) {
//	   System.out.println("User is in the URL");
//		RestAssured.baseURI=BASE_URL;
//	    
//	}
//
//	@When("he sends Patch request")
//	public void he_sends_Patch_request() {
//		System.out.println("User sends patch request");
//		request=RestAssured.given()
//				.contentType(ContentType.JSON)
//				.body(REQUEST_BODY);
//		response=request.patch();
//				
//	    
//	}
//
//	@Then("system sends a status code of {int}")
//	public void system_sends_a_status_code_of(Integer int1) {
//		output=response.asString();
//		System.out.println(output);
//		System.out.println(response.getStatusCode());
//	    
//	}
//	}
//
//
//	DELETE
//
//	package stepdefinition;
//
//	import java.net.ResponseCache;
//
//	import io.cucumber.java.en.Given;
//	import io.cucumber.java.en.Then;
//	import io.cucumber.java.en.When;
//	import io.restassured.RestAssured;
//	import io.restassured.response.Response;
//	import io.restassured.specification.RequestSpecification;
//
//	public class tc5_delete {
//		private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts/1";
//		Response response;
//		RequestSpecification request;
//		String output;
//	@Given("The user is in the URL for DELETE which is https:\\/\\/jsonplaceholder.typicode.com\\/posts\\/{int}")
//	public void the_user_is_in_the_URL_for_DELETE_which_is_https_jsonplaceholder_typicode_com_posts(Integer int1) {
//		System.out.println("User is in the URL");
//		RestAssured.baseURI=BASE_URL;
//	}
//
//	@When("the user sends delete request")
//	public void the_user_sends_delete_request() {
//		System.out.println("User sends DELETE request");
//		request=RestAssured.given();
//		response=request.delete();
//	    
//	}
//
//	@Then("the system sends a status code of {int} to the user")
//	public void the_system_sends_a_status_code_of_to_the_user(Integer int1) {
//		output=response.asString();
//		System.out.println(output);
//		System.out.println(response.getStatusCode());
//	    
//	}
//	}

}
