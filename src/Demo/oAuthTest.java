package Demo;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import Pojo.Api;
import Pojo.GetCourse;
import Pojo.WebAutomation;
import io.restassured.path.json.JsonPath;

public class oAuthTest {

	public static void main(String[] args) {
		
		String[] courseTitle = {"Selenium Webdriver Java","Cypress","Protractor"};
		
		String response = given()
				.formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W").formParams("grant_type", "client_credentials")
				.formParams("scope", "trust").when().log().all()
				.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();

		System.out.println(response);

		JsonPath js = new JsonPath(response);
		String access_token = js.getString("access_token");

		System.out.println(access_token);

		GetCourse gc = given().log().all().queryParam("access_token", access_token).when().log().all()
				.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);

		System.out.println(gc.getUrl());
		System.out.println(gc.getInstructor());
		System.out.println(gc.getLinkedIn());

		// Get price of Soap UI course

		String title = gc.getCourses().getApi().get(1).getCourseTitle();
		System.out.println(title);

		List<Api> apiCourses = gc.getCourses().getApi();
		for (int i = 0; i < apiCourses.size(); i++) {
			if (apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")) {
				System.out.println(apiCourses.get(i).getPrice());
			}
		}
		
		
		ArrayList<String>ary1 =new ArrayList<>();
		
		List<String>ary2 =Arrays.asList(courseTitle);
		
		List<WebAutomation>webCourseTitle = gc.getCourses().getWebAutomation();
		
		for (int i=0;i<webCourseTitle.size();i++)
		{
			ary1.add(webCourseTitle.get(i).getCourseTitle());
		}
		
		 Assert.assertTrue(ary1.equals(ary2));
	}

}
