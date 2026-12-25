package api;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.CreateUserAccount;
import base.BaseAPI;
import enums.Enums;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.response.Response;

import static utils.FakeDataGenerator.generateAddress1;
import static utils.FakeDataGenerator.generateAddress2;
import static utils.FakeDataGenerator.generateCity;
import static utils.FakeDataGenerator.generateCompany;
import static utils.FakeDataGenerator.generateCountry;
import static utils.FakeDataGenerator.generateDate;
import static utils.FakeDataGenerator.generateEmail;
import static utils.FakeDataGenerator.generateLastName;
import static utils.FakeDataGenerator.generateMobileNumber;
import static utils.FakeDataGenerator.generateMonth;
import static utils.FakeDataGenerator.generateName;
import static utils.FakeDataGenerator.generatePassword;
import static utils.FakeDataGenerator.generateState;
import static utils.FakeDataGenerator.generateTitle;
import static utils.FakeDataGenerator.generateYear;
import static utils.FakeDataGenerator.generatezipCode;
import static utils.FakeDataGenerator.genrateFirstName;

import org.assertj.core.api.Assertions;

public class APITests {


	@Test(priority = 1,groups = "api")
	public void createAccountTest(ITestContext context) {

		String email=generateEmail();
		String password= generatePassword();
		context.setAttribute("email", email);
		context.setAttribute("password",password);
		CreateUserAccount account=new CreateUserAccount(generateName(),  email, password, generateTitle(), 
				generateDate(), generateMonth(), generateYear(), genrateFirstName(), generateLastName(),
				generateCompany(), generateAddress1(), generateAddress2(), generateCountry(),  generatezipCode(), generateState(), generateCity(), generateMobileNumber());
		Response response = UserEndpoints.createAccount(account);

		Assertions.assertThat(response.statusCode()).isIn(200, 201);
		Assertions.assertThat(response.jsonPath().getInt("responseCode")).isEqualTo(201);
		System.out.println(response.statusCode());
		System.out.println(response.asPrettyString());
	}
	
	@Test(dependsOnMethods = "createAccountTest",priority=2,groups = "api")
	public void getUserByEmailTest(ITestContext context)
	{
		Response response=UserEndpoints.getByEmail(context.getAttribute("email").toString());
		System.out.println(response.prettyPrint());
		Assertions.assertThat(response.jsonPath().getInt("responseCode")).isEqualTo(200);
		Assertions.assertThat(response.jsonPath().getString("user.email")).isEqualTo(context.getAttribute("email").toString());
	}
	
	@Test(dependsOnMethods = "getUserByEmailTest",priority = 3,groups = "api")
	public void deleteUserAccountTest(ITestContext context)
	{
		Response response=UserEndpoints.deleteAccount(context.getAttribute("email").toString(), context.getAttribute("password").toString());
		Assertions.assertThat(response.jsonPath().getString("responseCode")).isEqualTo("200");
		System.out.println(response.asPrettyString());
	}


}

