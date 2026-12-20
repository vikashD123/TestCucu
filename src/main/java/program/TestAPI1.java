package program;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class TestAPI1 {

	
	@Test(enabled=false)
	public void testGet() {
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users/";
		RestAssured.given().header("Content-Type","Application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.when().get().then().statusCode(200).log().all();
	}
	@Test(enabled=false)
	public void testPost() {
		
		Faker fake=new Faker();
		JSONObject obj=new JSONObject();
		obj.put("name",fake.name().fullName());
		obj.put("email",fake.internet().emailAddress());
		obj.put("gender","male");
		obj.put("status","active");
		
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users";
		
		RestAssured.given().header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","Application/json")
		.contentType(ContentType.JSON).body(obj)
		.when().post().then().statusCode(201).log().all();
		
	}
	//8603768
	
	@Test(enabled=false)
	public void testPut() {
		
		JSONObject obj=new JSONObject();
		
		obj.put("name","manisha K");
		obj.put("email","manishaK@gmail.com");
		obj.put("gender","female");
		obj.put("status","inactive");
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users";
		
		RestAssured.given().header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","Application/json").body(obj)
		.when().put("/8603768").then().statusCode(200).log().all();
	}
	@Test(enabled=false)
	public void testPatch() {
		
		JSONObject obj=new JSONObject();
		
		obj.put("status","active");
		
		RestAssured.given().baseUri("https://gorest.co.in/public/v2/users")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","Application/json").body(obj)
		.when().patch("/8603768")
		.then().statusCode(200).log().all();
	}
	@Test(enabled=false)
	public void testDelete() {
		
		RestAssured.baseURI="https://gorest.co.in/public/v2/users";
		
		RestAssured.given().header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","Application/json")
		.when().delete("/8603768").then().statusCode(204).log().all();	
		
	}
	@Test(enabled=false)
	public void testResponseStatus() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","Application/json");
		
		Response resp=req.get();
		
		int code=resp.getStatusCode();
		
		String status_line=resp.getStatusLine();
		
		System.out.println(code+"\n"+status_line);
		
		Assert.assertEquals(code,200,"code didn't matched");
		
	    Assert.assertEquals(status_line,"HTTP/1.1 200 OK","status line didn't matched");
	    
	    System.out.println("status code and line verified successfully");
	}
	
	@Test(enabled=false)
	public void testRespHeader() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users")
		.header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.get();
		
		String head_val=resp.getHeader("Content-Type");
		
		System.out.println("Head Val-----"+head_val);
		
		Headers head=resp.getHeaders();
		
		for(Header hd:head) {
			
			System.out.println(hd.getName()+"::"+hd.getValue());
		}
		
		Assert.assertEquals(head_val,"application/json; charset=utf-8");
		
		System.out.println("content type validated successfully ");
		
	}
	@Test(enabled=false)
	public void testResponseBody() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users")
		.header("Content-Type","Application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.get();
	/*	
		ResponseBody body=resp.getBody();
		
		String val=body.asPrettyString();
		
		System.out.println(val);
		
		JsonPath path=body.jsonPath();
		
		int id=path.getInt("[0].id");
		
		String name=path.getString("[0].name");
		
		System.out.println("id----"+id+"----"+"name-----"+name);
		*/
		String body=resp.getBody().asPrettyString();
		
		System.out.println(body);
		
		int id=resp.jsonPath().getInt("[0].id");
		
		String name=resp.jsonPath().getString("[0].name");
		
		System.out.println(id+" "+name);
	}
	@Test(enabled=false)
	public void testQueryParam() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","application/json").queryParam("page",2);;
		
		Response resp=req.get();
		
		ResponseBody body=resp.getBody();
		
		String val=body.asPrettyString();
		
		System.out.println(val);
		
		JsonPath path=body.jsonPath();
		
		int id=path.getInt("[0].id");
		
		String name=path.getString("[0].name");
		
		System.out.println(id+" "+name);
	}
	@Test(enabled=false)
	public void testBasicAuth() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("http://postman-echo.com/");
		req.basePath("basic-auth").header("Content-Type","application/json");
		
		Response resp=req.auth().basic("postman","password").get();
		int code=resp.getStatusCode();
		String status_line=resp.getStatusLine();
		System.out.println(code+" "+status_line);
	}
	
	@Test(enabled=false)
	public void testDigest() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://httpbin.org/");
		req.basePath("digest-auth/undefined/user/password/MD5")
		.header("accept","application/json");
		Response resp=req.auth().digest("user","password").get();
		System.out.println(resp.getStatusCode()+" "+resp.getStatusLine());
		
	}
	@Test(enabled=false)
	public void testAPiKey() {
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("http://api.openweathermap.org/");
		req.basePath("geo/1.0/direct").queryParam("q","london")
		.queryParam("limit",5)
		.queryParam("appid","eaf82888b522560db7e5b79043858e44");
		
		Response resp=req.get();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		resp.prettyPrint();
		
		String name=resp.jsonPath().getString("[1].name");
		
		System.out.println(name);
	}
	@Test(enabled=false)
	public void testRetrieveQueryRequestSpecification() {
		
		JSONObject obj=new JSONObject();
		obj.put("name","vikashK");
		obj.put("email","vikashK@gmail.com");
		obj.put("status","active");
		obj.put("gender","male");
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users/").header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","application/json").body(obj.toJSONString());
		
		QueryableRequestSpecification query=SpecificationQuerier.query(req);
		
		System.out.println("base URI--------"+query.getBaseUri());
		System.out.println("base Path-------"+query.getBasePath());
		
		System.out.println("body--------"+query.getBody());
		
		Headers head=query.getHeaders();
		
		for(Header val:head) {
			
			System.out.println(val.getName()+" "+val.getValue());
		}
	}
	@Test
	public void testSendXMLDataAsPayload() {
		
		String xmlVal="<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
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
		req.basePath("v2/pet").headers("Content-Type","application/xml")
		.headers("accept","application/xml");
		
		Response resp=req.body(xmlVal).post();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		System.out.println(resp.getBody().asPrettyString());
		
	    resp.then().body("Pet.name",Matchers.equalTo("doggie"));
	    
	    resp.then().statusCode(Matchers.equalTo(200));
	    resp.then().statusLine(Matchers.containsString("OK"));
	    
	}
	
}
