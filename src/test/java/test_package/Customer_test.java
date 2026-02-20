package test_package;

import org.testng.annotations.Test;

import base_package.Base_class;
import page_package.Customer_page;

public class Customer_test extends Base_class
{
	@Test
	public void display() throws Exception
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
		
		Thread.sleep(3000);
		driver.navigate().back();
		//Thread.sleep(3000);
	}
}
