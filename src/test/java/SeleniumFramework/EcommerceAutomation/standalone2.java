package SeleniumFramework.EcommerceAutomation;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class standalone2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("dirash@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Dirash@1234");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		WebElement prod = products.stream().filter(product->
		product.findElement(By.tagName("b")).getText().equals(productName)).
		findFirst().orElse(null);
		
		WebElement addToCart = prod.findElement(By.cssSelector(".card-body button:last-of-type"));
		
		Actions actions = new Actions(driver);
		actions.moveToElement(addToCart).perform();

		
		addToCart.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-container")));
		
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		
		WebElement cartHead = driver.findElement(By.cssSelector("[routerlink*='cart']"));
		actions.moveToElement(cartHead).perform();
		cartHead.click();

		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		
		Boolean match = cartProducts.stream().
		anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		
		Assert.assertTrue(match);
		
		
		
		WebElement checkOut = driver.findElement(By.cssSelector(".totalRow button"));
		actions.moveToElement(checkOut).perform();
		checkOut.click();
		
		actions.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").perform();

		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
		WebElement placeOrder = driver.findElement(By.cssSelector(".action__submit"));
		actions.moveToElement(placeOrder).perform();
		placeOrder.click();
		
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		
		
	}

}
