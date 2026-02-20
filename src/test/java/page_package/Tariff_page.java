package page_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Tariff_page
{
WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"one\"]/div/div[3]/div[1]/h3/a")WebElement tariff_click;
	@FindBy(id="rental1")WebElement tariff_rental;
	@FindBy(name="local_minutes")WebElement tariff_localminutes;
	@FindBy(name="inter_minutes")WebElement tariff_internationalminutes;
	@FindBy(id="sms_pack")WebElement tariff_sms;
	@FindBy(id="minutes_charges")WebElement tariff_minutecharge;
	@FindBy(id="inter_charges")WebElement tariff_minuteintercharge;
	@FindBy(id="sms_charges")WebElement tariff_smscharge;
	@FindBy(name="submit")WebElement tariff_submit;
	
	//constructor
	public Tariff_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void click2()
	{
		tariff_click.click();
	}
	
	public void SetValues(String rental ,String localminute ,String internationalminute,String sms,String minutecharge,String minuteintercharge ,String smscharge)
	{
		tariff_rental.sendKeys("1500");
		tariff_localminutes.sendKeys("10");
		tariff_internationalminutes.sendKeys("2");
		tariff_sms.sendKeys("100");
		tariff_minutecharge.sendKeys("0.2");
		tariff_minuteintercharge.sendKeys("5");
		tariff_smscharge.sendKeys("50");
		
	}
	
	
	public void submit1()
	{
		tariff_submit.click();
	}
}
