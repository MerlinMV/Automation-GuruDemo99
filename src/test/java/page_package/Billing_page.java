package page_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Billing_page 
{
	WebDriver driver;
	

	@FindBy(xpath="//*[@id=\"one\"]/div/div[3]/div[2]/h3/a")WebElement Billing_page_click;
	@FindBy(id="customer_id")WebElement Billing_page_id;
	@FindBy(name="submit")WebElement Billing_page_submit;
	
	//constructor
	
	public Billing_page (WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	public void click4()
	{
		Billing_page_click.click();
	}
	
	public void id1()
	{
		Billing_page_id.sendKeys("1234");
	}
	public void submit4()
	{
		Billing_page_submit.click();
	}
}
