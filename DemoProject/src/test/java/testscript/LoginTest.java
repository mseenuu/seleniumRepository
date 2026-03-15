package testscript;

import java.io.IOException;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {

	@Test(priority=1 ,groups= {"regression"}, retryAnalyzer = retry.Retry.class)

	public void verifyTheUserIsAbleToLoginWithValidCredentials() throws IOException {

//		String userName = "admin";
//		String password = "admin";

		
		String userName = ExcelUtility.getStringData(1, 0, "loginpage");
		String password = ExcelUtility.getStringData(1, 1, "loginpage");
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterTheUsername(userName);
		loginPage.enterThePassword(password);
		loginPage.clickOnSignInButton();

	}

	@Test

	public void invalidUsernameAndValidPassword() throws IOException {

//		String userName = "user";
//		String password = "admin";
		
		String userName = ExcelUtility.getStringData(2, 0, "loginpage");
		String password = ExcelUtility.getStringData(2, 1, "loginpage");

		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterTheUsername(userName);
		loginPage.enterThePassword(password);
		loginPage.clickOnSignInButton();

	}

	@Test

	public void validUsernameAndInValidPassword() throws IOException {

//		String userName = "admin";
//		String password = "password";
		
		String userName = ExcelUtility.getStringData(3, 0, "loginpage");
		String password = ExcelUtility.getStringData(3, 1, "loginpage");

		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterTheUsername(userName);
		loginPage.enterThePassword(password);
		loginPage.clickOnSignInButton();

	}

	@Test

	public void invalidUsernameAndInValidPassword() throws IOException {

//		String userName = "user";
//		String password = "password";
		
		String userName = ExcelUtility.getStringData(4, 0, "loginpage");
		String password = ExcelUtility.getStringData(4, 1, "loginpage");

		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterTheUsername(userName);
		loginPage.enterThePassword(password);
		loginPage.clickOnSignInButton();

	}

}
