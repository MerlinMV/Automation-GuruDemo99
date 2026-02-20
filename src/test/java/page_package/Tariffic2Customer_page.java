package page_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.PageFactory;

public class Tariffic2Customer_page 
{
	WebDriver driver;
		
	

		@FindBy(xpath="//*[@id=\"one\"]/div/div[1]/div[2]/h3/a")WebElement tariff2Customer_click;
		@FindBy(id="customer_id")WebElement tariff2Customer_id;
		@FindBy(name="submit")WebElement tariff2Customer_submit;
		
		//constructor
		
		public Tariffic2Customer_page(WebDriver driver) 
		{
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		
		
		
		public void click3()
		{
			tariff2Customer_click.click();
		}
		public void id()
		{
			tariff2Customer_id.sendKeys("1234");
		}
		public void submit3()
		{
			tariff2Customer_submit.click();
		}
	

	
}
