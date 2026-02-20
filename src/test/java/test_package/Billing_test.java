package test_package;

import org.testng.annotations.Test;

import base_package.Base_class;
import page_package.Billing_page;
import page_package.Customer_page;
import page_package.Tariff_page;
import page_package.Tariffic2Customer_page;

public class Billing_test extends Base_class
{
	@Test
	public void display4() throws Exception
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
		
	
		Tariffic2Customer_page obj2=new Tariffic2Customer_page(driver);
		obj2.click3();
		obj2.id();
		obj2.submit3();
		
		//Thread.sleep(5000);
		driver.navigate().back();
		driver.navigate().back();
		
		
		Billing_page obj3=new Billing_page(driver);
		obj3.click4();
		obj3.id1();
		obj3.submit4();
		
	//	Thread.sleep(5000);
		driver.navigate().back();
	}
}
