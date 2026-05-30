package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddCustomerPage {
	
public WebDriver ldriver;
	
	public AddCustomerPage(WebDriver rdriver)
	{
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	By lnkCustomers_menu=By.xpath("//a[@href='#']//p[contains(text(),'Customers')]");
	By lnkCustomers_menuitem=By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]");
	
	By btnAddnew=By.xpath("//a[normalize-space()='Add new']");
	
	By txtEmail = By.xpath("//input[@id='Email']");
	By txtPassword = By.xpath("//input[@id='Password']");
	
	By txtcustomerRoles = By.xpath("//div[@class='input-group-append input-group-required']//div[@role='listbox']");
	
	By lstitemAdministrators = By.xpath("//span[normalize-space()='Administrators']");
	By lstitemRegistered = By.xpath("//span[normalize-space()='Registered']");
	By lstitemGuests = By.xpath("//li[normalize-space()='Guests']");
	By lstitemVendors = By.xpath("//span[normalize-space()='Vendors']");
	
	By drpmgrOfVendor = By.xpath("//select[@id='VendorId']");
	By rdMaleGender = By.xpath("//input[@id='Gender_Male']");
	By rdFemaleGendor = By.xpath("//input[@id='Gender_Female']");
	
	By txtFirstName = By.xpath("//input[@id='FirstName']");
	By txtLastName = By.xpath("//input[@id='LastName']");
	
	By txtDob = By.xpath("//input[@id='DateOfBirth']");
	
	By txtCompanyName = By.xpath("//input[@id='Company']");
	By txtAdminContent = By.xpath("//textarea[@id='AdminComment']");
	By btnSave = By.xpath("//button[@name='save']");
	
	//Actions Methods
	
	public String  getPageTitle() {
		
		return ldriver.getTitle();
	}
	
	public void clickOnCustomerMenu() {
		ldriver.findElement(lnkCustomers_menu).click();
	}
	public void clickOnCustomerMenuItem() {
		ldriver.findElement(lnkCustomers_menuitem).click();
	}
	public void clickOnAddnew() {
		ldriver.findElement(btnAddnew).click();
	}
	public void setEmail(String email) {
		ldriver.findElement(txtEmail).sendKeys(email);
	}
	public void setPassword(String password) {
		ldriver.findElement(txtPassword).sendKeys(password);
	}
	public void setCustomerRoles(String role) {
		if(!role.equals("Vendors")) {
			
			ldriver.findElement(By.xpath("//span[@title='delete']")).click();
			
		}
		ldriver.findElement(txtcustomerRoles).click();
		
		WebElement listitem;
		
		if(role.equals("Administrators")) {
			listitem=ldriver.findElement(lstitemAdministrators);
		}
		else if(role.equals("Guests")) {
			listitem=ldriver.findElement(lstitemGuests);
		}
		else if(role.equals("Registered")) {
			listitem=ldriver.findElement(lstitemRegistered);
		}
		else if(role.equals("Vendors")) {
			listitem=ldriver.findElement(lstitemVendors);
		}
		else
		{
			listitem=ldriver.findElement(lstitemGuests);
		}
		//listitem.click();
		
		JavascriptExecutor js = (JavascriptExecutor)ldriver;
		js.executeScript("arguments[0].click();", listitem);
	}
	
	public void setManagerOfVendor(String value) {
		Select drp = new Select(ldriver.findElement(drpmgrOfVendor));
		drp.selectByVisibleText(value);
	}
	
	public void setGender(String gender) {
		
		if(gender.equals("Male"))
		{
			ldriver.findElement(rdMaleGender).click();
		}
		if(gender.equals("Female"))
		{
			ldriver.findElement(rdFemaleGendor).click();
		}
		else
		{
			ldriver.findElement(rdMaleGender).click(); //Default
		}
		
	}
	public void setFirstName(String fname) {
		ldriver.findElement(txtFirstName).sendKeys(fname);
		
	}
	public void setLastName(String lname) {
		ldriver.findElement(txtLastName).sendKeys(lname);
		
	}
	public void setDob(String dob) {
		ldriver.findElement(txtDob).sendKeys(dob);
		
	}
	public void setCompanyName(String comname) {
		ldriver.findElement(txtCompanyName).sendKeys(comname);
	}
	public void setAdminContent(String content) {
		ldriver.findElement(txtAdminContent).sendKeys(content);
	}
	public void clickOnSave() {
		ldriver.findElement(btnSave).click();
	}
	

	

}





















