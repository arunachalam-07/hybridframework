package hybrid;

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
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.CreateUserAccount;
import io.restassured.response.Response;
import pages.HomePage;
import pages.LoginPage;
import ui.BaseTestUI;

public class HybridLoginTests extends BaseTestUI {
	
	@Test(groups = "hybrid")
	public void login(ITestContext context)
	{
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
		
		HomePage homePage=new HomePage();
		homePage.login();
		LoginPage loginPage=new LoginPage();
		loginPage.login(email, password);
		System.out.println( loginPage.loggedinUserText());
		Assert.assertTrue(loginPage.loggedinUserText().contains(account.getName()));
		loginPage.logout();
		
		Response deleteResponse=UserEndpoints.deleteAccount(email, password);
		Assertions.assertThat(deleteResponse.jsonPath().getString("responseCode")).isEqualTo("200");
		System.out.println(deleteResponse.asPrettyString());
		
		
		
	}

}
