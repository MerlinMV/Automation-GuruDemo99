package test_package;

import org.testng.annotations.Test;

import base_package.Base_class;
import page_package.Customer_page;
import page_package.Tariff_page;

public class Tariff_test extends Base_class
{
	@Test
	public void display1() throws Exception
	{
		Customer_page obj=new Customer_page(driver);
		obj.click1();
		obj.down();
		obj.firstname();
		obj.lastname();
		obj.email();
		obj.address();
		obj.phoneno();
		obj.submit();
		
		Thread.sleep(5000);
		driver.navigate().back();
		
		Tariff_page obj1=new Tariff_page(driver);
		obj1.click2();
		obj1.SetValues("1500","10","2","100","0.2","5","50");
		obj1.submit1();
		
		Thread.sleep(5000);
		driver.navigate().back();
	}
}
