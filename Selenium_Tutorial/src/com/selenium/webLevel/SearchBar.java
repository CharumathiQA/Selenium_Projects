package com.selenium.webLevel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchBar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());
        WebElement modalPopup = driver.findElement(By.cssSelector("span[role='button']"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", modalPopup);
		
		WebElement seachbarElement = driver.findElement(By.cssSelector("input[name='q']"));
		seachbarElement.sendKeys("mobiles");

		
		List<WebElement> suggestionList = driver.findElements(By.xpath("/html/body/div[1]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/div[2]/div/div/div/div/div/header/div[1]/div[1]/form/ul/li"));
		
		System.out.println("Total Countries Count ::"+suggestionList.size());
		
		for (WebElement aa : suggestionList) {
			System.out.println(aa.getText());
		}
		
		for (WebElement aa : suggestionList) {
			String countryCode = aa.getText();
			if(countryCode.contains("iphone"))
			{
				aa.click();
				break;
			}
		}

	}

}
