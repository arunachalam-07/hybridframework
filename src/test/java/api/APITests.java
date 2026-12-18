package api;

import org.testng.annotations.Test;

import base.BaseAPI;
import enums.Enums;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

public class APITests {

	@Test

	public void getAllproductsList() {
		Response response = BaseAPI.requestBuilder(Enums.API_BASE_URL).header("Content-Type", ContentType.JSON)
				.get("/productsList");

		Assertions.assertThat(response.getStatusCode()).isIn(200);

	
	}

}
