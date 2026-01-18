package Ecommerce.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Ecommerce.abstractComponents.AbsractComponents;

public class ProductCatalogue extends AbsractComponents{
	
	WebDriver driver;

	public ProductCatalogue(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		 
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector(".toast-container");
	
	public List<WebElement> getProducts()
	{
		waitfForElementToAppear(productsBy);
		return products;
	}
	
	public WebElement getproductByName(String productName)
	{
		
		WebElement prod = getProducts().stream().filter(product->
		product.findElement(By.tagName("b")).getText().equals(productName)).
		findFirst().orElse(null);
		return prod;
	}
	
	
	
	public void addProductToCart(String productName) throws InterruptedException
	{
		WebElement prod = getproductByName(productName);
		WebElement addToCartButton = prod.findElement(addToCart);
		scrollBy(addToCartButton);
		addToCartButton.click();
		waitfForElementToAppear(toastMessage);
		waitForElementToDissapear(spinner);

	}
	

}
