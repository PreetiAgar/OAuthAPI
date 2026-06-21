package RestAssuredAPIAutomation.OAuthAPI;
import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;
import pojoDeserialization.API;
import pojoDeserialization.GetCourse;
import pojoDeserialization.WebAutomation;
public class OAuthTest {
	
	
	public static void main(String[] args) {
		
		
	String response=given().formParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
	.formParams("client_secret","erZOWM9g3UtwNRj340YYaK_W")
	.formParams("grant_type","client_credentials")
	.formParams("scope","trust")
	.when().log().all()
	.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
	
	JsonPath js=new JsonPath(response);
	String accessToken=js.getString("access_token");
	System.out.println(accessToken);
	
	GetCourse gc=given().queryParams("access_token",accessToken).
	when().log().all().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
	
	System.out.println(gc.getCourses());
	
	//Print the price of WebAutomation course Selenium Webdriver java
	
	List<WebAutomation> webAutomationCourses=gc.getCourses().getWebAutomation();
	for (int i=0;i<webAutomationCourses.size();i++) 
	{
		if(webAutomationCourses.get(i).getCourseTitle().equalsIgnoreCase("Selenium Webdriver Java"))
		{
			System.out.println(webAutomationCourses.get(i).getPrice());
			break;
		}
	}
	
	// print all the course titles of api courses
	
	List<String> a = new ArrayList<String> ();   //arraylist to store course title string in array 
	
	List<API> apiCourses=gc.getCourses().getApi();
	
	for (int i=0;i<apiCourses.size();i++) {
		a.add(apiCourses.get(i).getCourseTitle());	
	}
	String[] courseTitles= {"Rest Assured Automation using Java","SoapUI Webservices testing"};
	List<String> expectedList= Arrays.asList(courseTitles);
	Assert.assertEquals(a, expectedList);
	}
}
