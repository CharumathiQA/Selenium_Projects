package com.selenium.webLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseEvents3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		 
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		Actions act=new Actions(driver);
		
		WebElement doubleClickElement = driver.findElement(By.xpath("//button[contains(text(),'D')]"));
	
		act.doubleClick(doubleClickElement).perform();
		
		driver.switchTo().alert().accept();
		
		WebElement rightClickElement = driver.findElement(By.xpath("//span[contains(text(),'right c')]"));
		
		act.contextClick(rightClickElement).perform();

	}

}
