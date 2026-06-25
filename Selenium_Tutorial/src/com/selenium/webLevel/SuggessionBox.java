package com.selenium.webLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SuggessionBox {

	public static void main(String[] args)throws InterruptedException {
		// TODO Auto-generated method stub
	
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		WebElement createAccountElement = driver.findElement(By.cssSelector("input#Register"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", createAccountElement);
		
		WebElement countryCodeElement = driver.findElement(By.cssSelector("div.countryCodeText"));
		
		countryCodeElement.click();
		
		List<WebElement> allcountriesList = driver.findElements(By.xpath("//div[@id='country_id']/ul/li"));
		
		System.out.println("Total Countries Count ::"+allcountriesList.size());
		
		for (WebElement aa : allcountriesList) {
			System.out.println(aa.getText());
		}
		
		for (WebElement aa : allcountriesList) {
			String countryCode = aa.getText();
			if(countryCode.endsWith("(+55)"))
			{
				aa.click();
				break;
			}
		} 
	}

}
