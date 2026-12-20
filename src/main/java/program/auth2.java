package program;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class auth2 {

	String client_id="Ae841qgHYd-8Se_E79XFAdmbOOHmqCOI5-JMwZgrFWrj_5u6s0gYZWbNCl9Ih6TUapuZRPagpd6n1Euj";
	
	String client_sec="EPa-_ljHkSCkwYlrbuXBqQMuYWpheRKdDNcx_VBIDhNt3cxZFT-STvz-m2L4615tYNhUHwzVS1RIAYS-";
	
	String auth;
	
	
	@Test
	public void testgenerateAuth() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://api-m.sandbox.paypal.com/");
		req.basePath("v1/oauth2/token");
		
		Response resp=req.auth().preemptive().basic(client_id,client_sec)
				.param("grant_type","client_credentials").post();
		
		System.out.println(resp.getStatusCode()+" "+resp.getStatusLine());
		
		System.out.println(resp.getBody().asPrettyString());
		
		auth=resp.jsonPath().getString("access_token");
		
		System.out.println("auth----------"+auth);
				
	}
	
	@Test(dependsOnMethods="testgenerateAuth")
	public void testuseAuth2() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://api-m.sandbox.paypal.com/");
		req.basePath("v1/invoicing/invoices")
		.queryParam("page",3).queryParam("page_size",4)
		.queryParam("total_count_required",true);
		
		Response resp=req.auth().oauth2(auth).get();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		System.out.println(resp.getBody().asPrettyString());
	}
	
}
