package com.e2eTest.automation.page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.e2eTest.automation.utils.BasePage;
import com.e2eTest.automation.utils.Setup;

public class CustomerPage extends BasePage {
	
	/* Retrieve Web elements */
	//Customers 
	
	@FindBy(how = How.XPATH, using = "//a[@href='#']//p[contains(text(),'Customers')]")
	private static WebElement listCustomers;
	
	@FindBy(how = How.XPATH, using = "//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]")
	private static WebElement btnCustomers ;
	
	@FindBy(how = How.XPATH, using = "SearchEmail")
	private static WebElement searchEmail ;
	
	@FindBy(how = How.ID, using = "SearchFirstName")
	private static WebElement searchFName ;
	
	@FindBy(how = How.ID, using = "SearchLastName")
	private static WebElement searchLName ;
	
	@FindBy(how = How.ID, using = "SearchMonthOfBirth")
	private static WebElement searchMonthBirth ;
	
	@FindBy(how = How.ID, using = "SearchDayOfBirth")
	private static WebElement searchDayBirth ;
	
	@FindBy(how = How.ID, using = "SearchRegistrationDateFrom")
	private static WebElement dateRegistrationFrom ;
	
	@FindBy(how = How.ID, using = "SearchRegistrationDateTo")
	private static WebElement dateRegistrationTo ;
	
	@FindBy(how = How.ID, using = "SelectedCustomerRoleIds_taglist")
	private static WebElement customersRoles ;
	
	@FindBy(how = How.ID, using = "search-customers")
	private static WebElement btnSearchCustomer  ;
	
	/* Create method */
	
	public CustomerPage() {
		super(Setup.getDriver());
		
	}
 
	
	public static WebElement getListCustomers() {
		return listCustomers;
	}
	  
	public static WebElement getBtnCustomers() {
		return btnCustomers;
	}
	
	public static WebElement getSearchEmail() {
		return searchEmail;
	}
	
	public static WebElement getSearchFName() {
		return searchFName;
	}
	
	public static WebElement getSearchLName() {
		return searchLName;
	}
	
	public static WebElement getSearchMonthBirth() {
		return searchMonthBirth;
	}
	
	public static WebElement getSearchDayBirth() {
		return searchDayBirth;
	}
	
	public static WebElement getDateRegistrationFrom() {
		return dateRegistrationFrom;
	}
	
	public static WebElement getDateRegistrationTo() {
		return dateRegistrationTo;
	}
	
	public static WebElement getCustomersRoles() {
		return customersRoles;
	}
	
	public static WebElement getBtnSearchCustomer() {
		return btnSearchCustomer;
	}
	
	
}
