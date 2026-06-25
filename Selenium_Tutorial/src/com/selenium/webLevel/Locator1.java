package com.selenium.webLevel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://seleniumbase.io/demo_page");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		WebElement element=driver.findElement(By.id("myTextInput"));
		element.click();
		element.sendKeys("admin");
		Thread.sleep(2000);
		element.clear();
		element.sendKeys("testing");
	}

}
