package api.endpoints;

import base.BaseAPI;
import enums.Enums;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static utils.FakeDataGenerator.*;

import api.payload.CreateUserAccount;
import api.routes.EndpointConstants;

public class UserEndpoints {
	
	private UserEndpoints()
	{
		
	}
	
	public static Response createAccount(CreateUserAccount account)
	{
		return BaseAPI.requestBuilder(Enums.BASE_URI).accept(ContentType.JSON)
		.formParam("name", account.getName())
		.formParam("email", account.getEmail())
		.formParam("password",account.getPassword())
		.formParam("title", account.getTitle())
		.formParam("birth_date",account.getBirthDate())
		.formParam("birth_month", account.getBirthMonth())
		.formParam("birth_year", account.getBirthYear())
		.formParam("firstname", account.getFirstName())
		.formParam("lastname", account.getLastName())
		.formParam("company", account.getCompany())
		.formParam("address1", account.getAddress1())
		.formParam("address2", account.getAddress2())
		.formParam("country", account.getCountry())
		.formParam("zipcode", account.getZipcode())
		.formParam("state", account.getState())
		.formParam("city", account.getCity())
		.formParam("mobile_number", account.getMobileNumber())
		.post(EndpointConstants.CREATE_ACCOUNT);
		
	}
	
	public static Response getByEmail(String email)
	{
		return BaseAPI.requestBuilder(Enums.BASE_URI).queryParam("email", email).get(EndpointConstants.GET_USER_BY_EMAIL);
	}
	
	public static Response deleteAccount(String email,String password)
	{
		return BaseAPI.requestBuilder(Enums.BASE_URI)
				.formParam("email", email)
				.formParam("password", password)
				.delete(EndpointConstants.DELETE_ACCOUNT);
	}

}
