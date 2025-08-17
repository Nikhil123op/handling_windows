package handling_windows;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class shopperstack {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	try {
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		driver.get("https://shoppersstack.com/products_page/82");
		WebElement ibutton=driver.findElement(By.xpath("//*[local-name()='svg' and @data-testid='InfoOutlinedIcon']"));
		ibutton.click();
		Thread.sleep(3000);
		
		Set<String> childs=driver.getWindowHandles();
		childs.remove(parent);
		
		for(String i: childs)
		{
			driver.switchTo().window(i);
			System.out.println(driver.getCurrentUrl());
			if(driver.getCurrentUrl().equals("https://www.flipkart.com/"));
			{
			Thread.sleep(2000);
			driver.manage().window().maximize();
			Thread.sleep(2000);
			//driver.findElement(By.linkText("Login")).click();
			driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");
			driver.findElement(By.id("nav-search-submit-button")).click();
			break;}
		}
		driver.close();
		Thread.sleep(2000);


		driver.switchTo().window(parent);
		driver.close();

	
	}
		
		finally
		{Thread.sleep(3000);
		driver.quit(); 
		}
	}

}
