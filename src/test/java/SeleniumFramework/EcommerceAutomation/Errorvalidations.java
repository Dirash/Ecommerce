package SeleniumFramework.EcommerceAutomation;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Ecommerce.TestComponents.BaseTest;
import Ecommerce.TestComponents.Retry;
import Ecommerce.pageObjects.CartPage;
import Ecommerce.pageObjects.CheckOutPage;
import Ecommerce.pageObjects.ConfirmationPage;
import Ecommerce.pageObjects.ProductCatalogue;

public class Errorvalidations extends BaseTest{
	
	@Test(groups = "ErrorValidations",retryAnalyzer = Retry.class)
	public void submitOrder() throws InterruptedException, IOException {
		String productName = "ZARA COAT 3";

		landingPage.loginapplication("dirasssdasdh@gmail.com", "Dirash@1234");
		Assert.assertEquals("Incorrect email or password", landingPage.getErrorMessage());
		
	}
	
	@Test
	public void productValidationError() throws InterruptedException, IOException {
		String productName = "ZARA COAT 3";

		ProductCatalogue productCatalogue = landingPage.loginapplication("dirash+1@gmail.com", "Dirash@1234");
		List<WebElement> products = productCatalogue.getProducts();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goTocart();

		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		

	}
}

