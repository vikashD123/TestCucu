package program;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class Rev1 {

	String client_id="Ae841qgHYd-8Se_E79XFAdmbOOHmqCOI5-JMwZgrFWrj_5u6s0gYZWbNCl9Ih6TUapuZRPagpd6n1Euj";
	
	String client_sec="EPa-_ljHkSCkwYlrbuXBqQMuYWpheRKdDNcx_VBIDhNt3cxZFT-STvz-m2L4615tYNhUHwzVS1RIAYS-";
	
	String auth;
	
	
	@Test(enabled=false)
	public void testgenerateAuth2() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://api-m.sandbox.paypal.com/");
		req.basePath("v1/oauth2/token");
		
		Response resp=req.auth().preemptive()
				.basic(client_id, client_sec)
				.param("grant_type","client_credentials")
				.post();
		
		System.out.println(resp.getStatusCode()+" "+resp.getStatusLine());
		
		System.out.println(resp.getBody().asPrettyString());
		
		auth=resp.jsonPath().getString("access_token");
		
		System.out.println("auth---------"+auth);
		
		
	}
	@Test(dependsOnMethods ="testgenerateAuth2",enabled=false)
	public void testuseauth2() {
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://api-m.sandbox.paypal.com/");
		req.basePath("v1/invoicing/invoices")
		.header("Content-Type","application/json")
		.queryParam("page",3).queryParam("page_size",4)
		.queryParam("total_count_required",true);
		
		Response resp=req.auth().oauth2(auth).get();
		
		System.out.println(resp.getStatusCode()+" "+resp.getStatusLine());
		
		resp.prettyPrint();
		
		String val=resp.jsonPath().getString("links.rel");
		
		System.out.println(val);
		
		resp.then().statusCode(Matchers.equalTo(200));
		resp.then().statusLine(Matchers.containsString("HTTP"));
		resp.then().body("links[0].rel",Matchers.containsString("self"));
	}
	@Test(enabled=false)
	public void testdeserialization() {
		
		JSONObject obj=new JSONObject();
		obj.put("name","Jackson mehh");
		obj.put("email","jacksonmahh2@gmail.com");
		obj.put("gender","male");
		obj.put("status","active");
		
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users").header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.body(obj.toJSONString()).post();
		
		resp.prettyPrint();
		
		Des1 val=resp.as(Des1.class);
		
	    System.out.println(val.email);
		
		resp.then().body("name",Matchers.equalToIgnoringCase("Jackson mehh"));	
	}
	@Test(enabled=false)
	public void testRetrieveQueryRequestSpecification() {
		
		JSONObject obj=new JSONObject();
		obj.put("name","Mahinder");
		obj.put("email","Mahinderg@gmail.com");
		obj.put("gender","female");
		obj.put("status","active");
				
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users/")
		.header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.body(obj.toJSONString());
		
		QueryableRequestSpecification query=SpecificationQuerier.query(req);
		System.out.println(query.getBasePath()+" "+query.getBaseUri());
		
		Headers head=query.getHeaders();
		
		for(Header hd:head) {
			
			System.out.println(hd.getName()+" "+hd.getValue());
		}
	}
	@Test(enabled=false)
	public void testXmL() {
		
		String xmlval="<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
				+ "<Pet>\r\n"
				+ "	<id>0</id>\r\n"
				+ "	<Category>\r\n"
				+ "		<id>0</id>\r\n"
				+ "		<name>string</name>\r\n"
				+ "	</Category>\r\n"
				+ "	<name>doggie</name>\r\n"
				+ "	<photoUrls>\r\n"
				+ "		<photoUrl>string</photoUrl>\r\n"
				+ "	</photoUrls>\r\n"
				+ "	<tags>\r\n"
				+ "		<Tag>\r\n"
				+ "			<id>0</id>\r\n"
				+ "			<name>string</name>\r\n"
				+ "		</Tag>\r\n"
				+ "	</tags>\r\n"
				+ "	<status>available</status>\r\n"
				+ "</Pet>";
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://petstore.swagger.io/");
		req.basePath("v2/pet").header("accept","application/xml")
		.header("Content-Type","application/xml");
		
		Response resp=req.body(xmlval).post();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		resp.prettyPrint();
		
		resp.then().statusCode(Matchers.equalTo(200));
		resp.then().statusLine(Matchers.containsString("HTTP"));
		resp.then().body("Pet.name",Matchers.equalToIgnoringCase("doggie"));
		
	}
	
	
}
