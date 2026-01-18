package Ecommerce.abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Ecommerce.pageObjects.CartPage;
import Ecommerce.pageObjects.OrderPage;

public class AbsractComponents {

	WebDriver driver;
	Actions actions;

	public AbsractComponents(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		this.actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy( css ="[routerlink*='cart']")
	WebElement cartHead;
	
	@FindBy( css ="[routerlink*='myorders']")
	WebElement orderHeader;
	


	public void waitfForElementToAppear(By findby) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	}
	
	public void waitfForwebElementToAppear(WebElement findby) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.visibilityOf(findby));
	}
	
	public void waitForElementToDissapear(WebElement ele) throws InterruptedException
	{
		Thread.sleep(1000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.invisibilityOf(ele));

	}

	public void scrollBy(WebElement ele)
	{

		actions.moveToElement(ele).perform();
        	
	}
	
	public CartPage goTocart()
	{	
		
		scrollBy(cartHead);
		cartHead.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public  OrderPage gotoOrdersPage()
	{
		orderHeader.click();
		OrderPage page = new OrderPage(driver);
		return page;
		
		
		
	}
}
