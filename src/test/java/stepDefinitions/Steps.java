package stepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.Before;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import pageObjects.AddCustomerPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class Steps extends BaseClass {


	@Given("^User Launch Chrome browser$")
	public void user_Launch_Chrome_browser() {

		lp = new LoginPage(driver);

	}

	@When("^User opens URL \"([^\"]*)\"$")
	public void user_opens_URL(String url) {
		logger.info("****opening url ****");

		driver.get(url);

	}

	@When("^User enters Email as \"([^\"]*)\" and Password as \"([^\"]*)\"$")
	public void user_enters_Email_as_and_Password_as(String email, String pass) {
		logger.info("****Providing login Details ****");

		lp.setUserName(email);
		lp.setPassword(pass);

	}

	@When("^Click on Login$")
	public void click_on_Login() {
		logger.info("****Login Started ****");

		lp.clickLogin();

	}

	@Then("^Page Title should be \"([^\"]*)\"$")
	public void page_Title_should_be(String title) {

		if (driver.getPageSource().contains("Login was unsuccessful")) {
			driver.close();
			logger.info("**login passed ****");
			Assert.assertTrue(false);
		} else {
			logger.info("****Login failed ****");
			Assert.assertEquals(title, driver.getTitle());
		}

	}

	@When("^User click on Log out link$")
	public void user_click_on_Log_out_link() throws InterruptedException {
		lp.clickLogout();
		Thread.sleep(3000);

	}

	@Then("^close browser$")
	public void close_browser() {

		logger.info("****Closing Browser ****");

		driver.quit();

	}

	// customer features step
	// definition.........................................................................................

	@Then("^User can view Dashboard$")
	public void user_can_view_Dashboard() {

		addCust = new AddCustomerPage(driver);
		Assert.assertEquals("Dashboard / nopCommerce administration", addCust.getPageTitle());

	}

	@When("^User click on customers Menu$")
	public void user_click_on_customers_Menu() {

		addCust.clickOnCustomerMenu();
	}

	@When("^click customers Menu Item$")
	public void click_customers_Menu_Item() {

		addCust.clickOnCustomerMenuItem();
	}

	@When("^click on Add new button$")
	public void click_on_Add_new_button() {

		addCust.clickOnAddnew();
	}

	@Then("^User can view Add new customer page$")
	public void user_can_view_Add_new_customer_page() {

		Assert.assertEquals("Add a new customer / nopCommerce administration", addCust.getPageTitle());
	}

	@When("^User enter customer info$")
	public void user_enter_customer_info() throws InterruptedException {

		String email = radomestring() + "@gmail.com";
		addCust.setEmail(email);
		addCust.setPassword("tast123");
		// Registered - default
		// The customer cannot br in both 'Guests' and 'Registered' customer roles
		// Add the customer to 'Guests' or'Registered customer role'
		addCust.setCustomerRoles("Guests");
		Thread.sleep(3000);

		addCust.setManagerOfVendor("Vendor 2");
		addCust.setFirstName("Swapnil");
		addCust.setLastName("Kumar");
		addCust.setDob("4/07/1994");
		addCust.setCompanyName("Cognizant");
		addCust.setAdminContent("This is for testing....");

	}

	@When("^click on save button$")
	public void click_on_save_button() {

		addCust.clickOnSave();
	}

	@Then("^User can view confirmation message \"([^\"]*)\"$")
	public void user_can_view_confirmation_message(String msg) {

		Assert.assertTrue(driver.findElement(By.tagName("body")).getText()
				.contains("The new customer has been added successfully"));

	}

	// steps for searching a customer using email id

	@When("^Enter customer EMail$")
	public void enter_customer_EMail() {

		searchCust = new SearchCustomerPage(driver);
		searchCust.setEmail("victoria_victoria@nopCommerce.com");

	}

	@When("^Click on Search button$")
	public void click_on_Search_button() throws InterruptedException {

		searchCust.clickSearch();
		Thread.sleep(3000);

	}

	@Then("^User should found Email in the Search table$")
	public void user_should_found_Email_in_the_Search_table() {

		boolean status = searchCust.searchCustomerByEmail("victoria_victoria@nopCommerce.com");
		Assert.assertEquals(true, status);

	}

	// steps for searching a customer by using FirstName and LastName

	@When("^Enter customer FirstName$")
	public void enter_customer_FirstName() {

		searchCust = new SearchCustomerPage(driver);
		searchCust.setFirstName("Victoria");

	}

	@When("^Enter customer LastName$")
	public void enter_customer_LastName() {

		searchCust.setLastName("Terces");

	}

	@Then("^User should found Name in the Search table$")
	public void user_should_found_Name_in_the_Search_table() {

		boolean status = searchCust.searchCustomerByName("Victoria Terces");
		Assert.assertEquals(true, status);
	}

}
