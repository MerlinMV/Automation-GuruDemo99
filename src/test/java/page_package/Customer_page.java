package page_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Customer_page 
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"one\"]/div/div[1]/div[1]/h3/a")WebElement customer_click;
	@FindBy(xpath="//*[@id=\"main\"]/div/form/div/div[1]/label")WebElement customer_down;
	@FindBy(id="fname")WebElement customer_firstname;
	@FindBy(id="lname")WebElement customer_lastname;
	@FindBy(id="email")WebElement customer_email;
	@FindBy(name="addr")WebElement customer_address;
	@FindBy(id="telephoneno")WebElement customer_phoneno;
	@FindBy(name="submit")WebElement customer_submit;
	
	//constructor
	public Customer_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void click1()
	{
		customer_click.click();
	}
	
	public void down()
	{
		customer_down.click();
	}
	
	public void firstname()
	{
		customer_firstname.sendKeys("merlin");
	}
	
	public void lastname()
	{
		customer_lastname.sendKeys("mary");
	}
	
	public void email()
	{
		customer_email.sendKeys("abc@gamil.com");
	}
	
	public void address()
	{
		customer_address.sendKeys("Abhgbguguhghcgbug,Kerala,India");
	}
	
	public void phoneno()
	{
		customer_phoneno.sendKeys("123456789");
	}
	
	public void submit()
	{
		customer_submit.click();
	
	}
}
