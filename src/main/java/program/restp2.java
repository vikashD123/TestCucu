package program;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class restp2 {
	
	

	@Test(enabled=false)
	public void testGet() {
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users/";
		
		RestAssured.given().header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.when().get().then().statusCode(Matchers.equalTo(200))
		.statusLine(Matchers.containsString("OK")).log().all();
		
	}
	@Test(enabled=false)
	public void testPost() {
		JSONObject obj=new JSONObject();
		obj.put("name","vikash");
		obj.put("gender","male");
		obj.put("email","vikash2K@gmail.com");
		obj.put("status","active");
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users";
		RestAssured.given().header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.body(obj.toJSONString()).when().post()
		.then().statusCode(201).log().all();
	}
	@Test(enabled=false)
	public void testPut() {
		
		JSONObject obj=new JSONObject();
		obj.put("name","Manisha K");
		obj.put("gender","female");
		obj.put("email","ManishaK@hotmail.com");
		obj.put("status","active");
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users";
		
		RestAssured.given().header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.body(obj).when().put("/8605996").then().statusCode(200).log().all();
		
	}
	@Test(enabled=false)
	public void testPatch() {
		JSONObject obj=new JSONObject();
		obj.put("status","inactive");
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users";
		RestAssured.given().body(obj)
		.header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.when().patch("/8605996").then().statusCode(200).log().all();
	}
	@Test(enabled=false)
	public void testDelete() {
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users";
		RestAssured.given().header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.when().delete("/8605996").then().statusCode(204).log().all();
	}
	@Test(enabled=false)
	public void testResponseStatus() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users/")
		.header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.get();
	    
		int code=resp.getStatusCode();
		String status_value=resp.getStatusLine();
		
		System.out.println(code+" "+status_value);
		
		resp.prettyPrint();
	 
		Assert.assertEquals(status_value,"HTTP/1.1 200 OK","val didn't march");
		
		System.out.println("status code matched successfully");
	}
	@Test(enabled=false)
	public void testHTTPResponseHeader() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users/").header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.get();
		
		String head_val=resp.getHeader("Content-Type");
		
		System.out.println(head_val);
		
		Headers head=resp.getHeaders();
		
		for(Header hd:head) {
			
			System.out.println(hd.getName()+"::"+hd.getValue());
		}
		
		resp.then().header("Content-Type",Matchers.containsString("application/json"));
	}
	
	@Test(enabled=false)
	public void testJSONResponseBody() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users/").header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.get();
		
		resp.prettyPrint();
		
		JsonPath path=resp.jsonPath();
		
		int id=path.getInt("[0].id");
		
		System.out.println("id----"+id);
		
		resp.then().body("id",Matchers.hasItem(8605993));
		resp.then().body("[0].name",Matchers.equalToIgnoringCase("vikash"));
		
		
	}
	@Test(enabled=false)
	public void testQueryParam() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users/").header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.queryParam("page",2);
		
	
		Response resp=req.get();
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		resp.prettyPrint();	
		
		resp.then().statusLine(Matchers.equalTo("HTTP/1.1 200 OK"));
		
		resp.then().body("[0].name",Matchers.equalToIgnoringCase("Pres. Lakshminath Devar"));
		
		
	}
	@Test(enabled=false)
	public void testBasicAuthentication() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("http://postman-echo.com/");
		req.basePath("basic-auth");
		
		Response resp=req.auth().preemptive().basic("postman","password").get();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		System.out.println(resp.getBody().asPrettyString());
		
		resp.then().body("authenticated",Matchers.equalTo(true));
		
		
	}
	@Test(enabled=false)
	public void testDigest() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://httpbin.org/");
		req.basePath("digest-auth/undefined/user/password/MD5")
		.header("accept","application/json");
		
		Response resp=req.auth().digest("postman","password").get();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		System.out.println(resp.getBody().asPrettyString());
		
	}
	@Test(enabled=false)
	public void testAPIKeyAuthentication() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("http://api.openweathermap.org/");
		req.basePath("geo/1.0/direct").queryParam("q","London")
		.queryParam("limit",5).queryParam("appid","eaf82888b522560db7e5b79043858e44");
		
		Response resp=req.get();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		resp.prettyPrint();
		
	}
	
}
