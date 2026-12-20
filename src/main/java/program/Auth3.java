package program;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.hamcrest.Matchers;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;



import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class Auth3 {
	
	String client_id="Ae841qgHYd-8Se_E79XFAdmbOOHmqCOI5-JMwZgrFWrj_5u6s0gYZWbNCl9Ih6TUapuZRPagpd6n1Euj";
	String client_sec="EPa-_ljHkSCkwYlrbuXBqQMuYWpheRKdDNcx_VBIDhNt3cxZFT-STvz-m2L4615tYNhUHwzVS1RIAYS-";
	
	String auth;

	@Test(enabled=false)
	public void testCreateAuth() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://api-m.sandbox.paypal.com/");
		req.basePath("v1/oauth2/token");
		
		Response resp=req.auth().preemptive()
				.basic(client_id, client_sec)
				.param("grant_type","client_credentials").post();
		
	   System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
	   
	   resp.prettyPrint();
	   
	   auth=resp.jsonPath().getString("access_token");
	   
	   System.out.println("auth val-----"+auth);
	}
	
	@Test(dependsOnMethods="testCreateAuth",enabled=false)
	public void testuseAuth() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://api-m.sandbox.paypal.com/");
		req.basePath("v1/invoicing/invoices").queryParam("page_size",3)
		.queryParam("page",3).queryParam("total_count_required",true);
		
		Response resp=req.auth().oauth2(auth).get();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		resp.prettyPrint();
	
	}
	@Test(enabled=false)
	public void testDeserializetheJSONResponse() {
		
		JSONObject obj=new JSONObject();
		obj.put("name","Majeshkkk");
		obj.put("email","Maheshjhj@gmail.com");
		obj.put("gender","male");
		obj.put("status","active");
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users/").header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.body(obj.toJSONString()).post();
		
		//Deserilization

		resp.prettyPrint();
		
		resp.then().body("name",Matchers.equalToIgnoringCase("majeshkkk"));
		
        DesiVal val=resp.as(DesiVal.class);
		
		System.out.println(val.name);
		System.out.println(val.email);
		System.out.println(val.gender);
		System.out.println(val.status);
	}
	@Test(enabled=false)
	public void testRetrieveQueryRequest() {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public");
		req.basePath("v2/users").queryParam("page",2)
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d")
		.header("Content-Type","application/json");
		
		 Response resp=req.get();
		
		 QueryableRequestSpecification query=SpecificationQuerier.query(req);
		 
		 System.out.println("Base Uri-------"+query.getBaseUri());
		 
		 System.out.println("base Path-------"+query.getBasePath());
		 
		 Headers head=resp.getHeaders();
		 
		 for(Header hd:head) {
			 
			 System.out.println(hd.getName()+"::"+hd.getValue());
		 }	 
	}
	@Test(enabled=false)
	public void testValidateXMLresponse() {
		
		String xml_val="<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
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
		req.basePath("v2/pet").header("Content-Type","application/xml")
		.header("accept","application/xml");
		
		Response res=req.body(xml_val).post();
		
		System.out.println(res.getStatusCode());
		System.out.println(res.getStatusLine());
		
		res.prettyPrint();
		
		res.then().body("Pet.name",Matchers.equalTo("doggie"));
		
		System.out.println("name verified successfully");
		
	}
	@Test(enabled=false)
	public void testCreateJSONObjectUsingJavaMap() {
		/*{
    "name": "Tenali Ramakrishna",
    "gender": "male",
    "email": "tenali.ramakrishna@15ce.com",
    "status": "active",
     
     "Hobbies":["Music","Coding","Games"],

      "TechSkill":{

        "Programming Language":"Java",
        "Web language":"Javascript",
        "Testing":"Selenium"

                  }
}		 */
		
		
		Map<String,Object>map=new HashMap<>();
		map.put("name","Vikash KJ");
		map.put("gender","male");
		map.put("email","vikashKJ@hotmail.com");
		map.put("status","active");
		
		ArrayList<String>val=new ArrayList<>();
		
		val.add("Music");
		val.add("Coding");
		val.add("Games");
		
		map.put("hobbies",val);
		
		Map<String,String>techskill=new HashMap<>();
		techskill.put("Programming Language","java");
		techskill.put("weblanguage","javascript");
		techskill.put("testing","selenoum");
		
		map.put("TechSkill",techskill);
		
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users").header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.body(map).post();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		resp.prettyPrint();
		
	}
	@Test(enabled=false)
	public void testJssonArray() {
		
		JSONObject obj1=new JSONObject();
		obj1.put("name","Shalaka VH");
		obj1.put("email","ShalakaVH@gmail");
		obj1.put("gender","female");
		obj1.put("status","active");
		
		JSONObject obj2=new JSONObject();
		obj2.put("name","Priya SS");
		obj2.put("email","PriyaSS@gmail");
		obj2.put("gender","female");
		obj2.put("status","active");
		
		JSONObject obj3=new JSONObject();
		obj3.put("name","RIDA Ganesha");
		obj3.put("email","RIDAGanesha@gmail");
		obj3.put("gender","female");
		obj3.put("status","inactive");
		
		JSONArray val=new JSONArray();
		
		val.add(obj1);
		val.add(obj2);
		val.add(obj3);
		
		for(Object obj:val) {
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://gorest.co.in/public/");
		req.basePath("v2/users/")
		.header("Content-Type","application/json")
		.header("Authorization","Bearer 5b264fa6eb3fcbf2a3a6d480d07ed2793aee63618a974be6b0c8558043812e2d");
		
		Response resp=req.body(obj).post();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		System.out.println(resp.getBody().asPrettyString());
		
		}
	}
	
	@Test(enabled=false)
	public void testUploadFile() {
		
		File src=new File("./files/Screendemo2.png");
		RequestSpecification req=RestAssured.given();
		req.baseUri("https://petstore.swagger.io/");
		req.basePath("v2/pet/99/uploadImage").header("accept","application/json");
		
		Response resp=req.multiPart("files",src).post();
		
		System.out.println(resp.getStatusCode()+" "+resp.getStatusLine());
	}
	@Test(enabled=false)
	public void testowncreatedAPIGet() {
	
		RequestSpecification req=RestAssured.given();
		
		req.baseUri("http://localhost:3000/");
		req.basePath("users");
		Response resp=req.get();
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		System.out.println(resp.getBody().asPrettyString());
		
		resp.then().statusCode(Matchers.equalTo(200));
		resp.then().statusLine(Matchers.containsString("OK"));
		
		resp.then().body("[0].name",Matchers.containsString("vikash"));
		
	}
	
	@Test
	public void testCreateAPIPOST() {
		
		JSONObject obj=new JSONObject();
		obj.put("id",3);
		obj.put("name","mahi gill");
		obj.put("age",21);
		
		JSONObject obj1=new JSONObject();
		obj1.put("id",4);
		obj1.put("name","shalini sh");
		obj1.put("age", 24);
		
		JSONArray val=new JSONArray();
		val.add(obj);
		val.add(obj1);
		
		RequestSpecification req=RestAssured.given();
		req.baseUri("http://localhost:3000/");
		req.basePath("users");
		
		for(Object val2:val) {
		
		Response resp=req.body(val2.toString()).post();
		
		System.out.println(resp.getStatusCode()+"\n"+resp.getStatusLine());
		
		System.out.println(resp.getBody().asPrettyString());
		
		}
	}
	
}
