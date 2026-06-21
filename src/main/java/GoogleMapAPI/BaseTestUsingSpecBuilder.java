package GoogleMapAPI;
import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import googleApiPojo.PojoSerialization;
import googleApiPojo.locationSubclass;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseTestUsingSpecBuilder {

	public static void main(String[] args) {
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		PojoSerialization p= new PojoSerialization();
		p.setAccuracy(50);
		p.setAddress("29, side layout, cohen 09");
		p.setLanguage("French-IN");
		
		locationSubclass l= new locationSubclass();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		p.setLocation(l);
		
		p.setName("Frontline house");
		p.setPhone_number("(+91) 983 893 3937");
		
		List<String> typeList=new ArrayList<String>();
		typeList.add("shoe park"); typeList.add("shop"); 
		p.setTypes(typeList);
		
		p.setWebsite("http://google.com");
		
		/*Response res=given().queryParam("key","qaclick123").body(p)
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200).extract().response();*/
		
		RequestSpecification req =new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123")
				.setContentType(ContentType.JSON).build();
				 
				 
		ResponseSpecification resspec =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
		RequestSpecification res=given().spec(req).body(p);

		Response response =res.when().post("/maps/api/place/add/json").
				then().spec(resspec).extract().response();

				String responseString=response.asString();
				System.out.println(responseString);

	}

}
