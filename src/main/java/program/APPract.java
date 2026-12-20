package program;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;



import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;


public class APPract {

	@Test(enabled=false)
	public void testHTTPResponseStatus() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://gorest.co.in");
		req.basePath("/public/v2/users/");
		
		Response resp=req.get();
		
		int code=resp.getStatusCode();
		
		String line=resp.getStatusLine();
		
		System.out.println(code+"\n"+line);
		
		Assert.assertEquals(code,200,"status code didn,t matched");
		
		System.out.println("status code verified");
		
		Assert.assertEquals(line,"HTTP/1.1 200 OK","status line is not valied");
		
		System.out.println("status line verified successfully");
		
	}
	@Test(enabled=false)
	public void testhttpresposeHeader() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/");
		req.basePath("public/v2/users/");
		
		Response resp=req.get();
		
		String head_val=resp.getHeader("Content-type");
		
		System.out.println(head_val);
		
		Headers head=resp.getHeaders();
		
		for(Header hd:head) {
			
			System.out.println(hd.getName()+"::"+hd.getValue());
		}
		
		Assert.assertEquals(head_val,"application/json; charset=utf-8","content type didn't matched");
	}
	
	@Test(enabled=false)
	public void testrespbody() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/");
		req.basePath("/public/v2/users/").header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.get();
		
		ResponseBody body=resp.getBody();
		
		String val=body.asPrettyString();
		
		System.out.println(val);
		
		JsonPath path=body.jsonPath();
		
		String name=path.get("[0].name");
		
		String email=path.getString("[0].email");
		
		System.out.println("username----"+name+" "+"email----------"+email);
	}
	@Test(enabled=false)
	public void testQueryparam() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users").queryParam("page",2)
		.header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.get();
		
		String val=resp.getBody().asPrettyString();
		
		System.out.println(val);
		
		int id=resp.jsonPath().getInt("[0].id");
		
		String name=resp.jsonPath().getString("[3].name");
		
		System.out.println(id+" "+name);
		
		Assert.assertEquals(name,"Miss Daevi Arora","value didn't matched");
	}
	
	@Test(enabled=false)
	public void testbasicAuth() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("http://postman-echo.com");
		req.basePath("/basic-auth");
		
		Response resp=req.auth().preemptive().basic("postman","password").get();
			
		int code=resp.getStatusCode();
		
		String status_line=resp.getStatusLine();
		
		System.out.println(code+" "+status_line);
		
		Assert.assertEquals(status_line,"HTTP/1.1 200 OK","status line didn't matched");
	}
	@Test(enabled=false)
	public void testDigestAuth() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://httpbin.org/");
		req.basePath("digest-auth/undefined/user/password/MD5");
		
		Response resp=req.auth().digest("user","password").get();
		
		System.out.println(resp.getStatusCode()+" "+resp.getStatusLine());
		
		Assert.assertEquals(resp.getStatusLine(),"HTTP/1.1 200 OK","status line didn't matched");
	}
	@Test(enabled=false)
	public void testAPI() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("http://api.openweathermap.org/");
		req.basePath("geo/1.0/direct").queryParam("q","bihar")
		.queryParam("limit",5).queryParam("appid","eaf82888b522560db7e5b79043858e44");
		
		Response resp=req.get();
		
		System.out.println(resp.getStatusCode()+" "+resp.getStatusLine());
		
		resp.prettyPrint();
		
		Assert.assertEquals(resp.getStatusLine(),"HTTP/1.1 200 OK");
		
		System.out.println("appi key validated");
	}
	
	@Test
	public void testDesiarlize() {
		
		JSONObject obj=new JSONObject();
		obj.put("name","VishalKishra");
		obj.put("email","vishalmishr02a@gmail.com");
		obj.put("gender","male");
		obj.put("status","active");
		
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users").header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","application/json");
		
		Response resp=req.body(obj.toJSONString()).post();
		
		resp.prettyPrint();
		
		DeserializetheJSONResponse val=resp.as(DeserializetheJSONResponse.class);
		
		System.out.println(val.email);
		System.out.println(val.gender);
		System.out.println(val.name);
		System.out.println(val.status);
			
	}
}
