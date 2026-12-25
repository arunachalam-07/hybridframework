package base;

import static io.restassured.RestAssured.given;

import enums.Enums;
import io.restassured.specification.RequestSpecification;
import utils.ConfigPropertyReader;

public class BaseAPI {
	
	
	public static RequestSpecification requestBuilder(Enums key)
	{
		return given().baseUri(ConfigPropertyReader.getValue(key).toString()).log().all();
	}

}
