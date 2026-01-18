package SeleniumFramework.EcommerceAutomation;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Ecommerce.TestComponents.BaseTest;
import Ecommerce.pageObjects.CartPage;
import Ecommerce.pageObjects.CheckOutPage;
import Ecommerce.pageObjects.ConfirmationPage;
import Ecommerce.pageObjects.LandingPage;
import Ecommerce.pageObjects.OrderPage;
import Ecommerce.pageObjects.ProductCatalogue;

public class StandAloneTest extends BaseTest {

	String productName = "ZARA COAT 3";
	@Test(dataProvider = "getData", groups="purchaseOrder")
	public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException {
		

		ProductCatalogue productCatalogue = landingPage.loginapplication(input.get("email"), input.get("pass"));
		List<WebElement> products = productCatalogue.getProducts();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goTocart();

		Boolean match = cartPage.verifyProductDisplay(input.get("product"));

		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goTocheckOut();
		checkOutPage.selectcountry("India");
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		

	}

	
	//to verify zara code is placed successfully and siplaying in orderpage
	@Test(dependsOnMethods = {"submitOrder"})
	public void OrderHistoryTest() {
		ProductCatalogue productCatalogue = landingPage.loginapplication("dirash@gmail.com", "Dirash@1234");
		OrderPage orderPage = productCatalogue.gotoOrdersPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));	
		
		
	}

	@DataProvider
	public Object[][] getData() throws IOException
	{
		
		HashMap<String, String> map =new HashMap<String, String>();

		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//Ecommerce//data//PurchaseOrder.data");
		
		return new Object[][] {
			{data.get(0) },
			{data.get(1)}
		};
		
	}
//	map.put("email", "dirash@gmail.com");
//	map.put("pass", "Dirash@1234");
//	map.put("product", "ZARA COAT 3");
//	
//	HashMap<String, String> map2 =new HashMap<String, String>();
//	map2.put("email", "dirash+1@gmail.com");
//	map2.put("pass", "Dirash@1234");
//	map2.put("product", "ADIDAS ORIGINAL");
	

	
}
