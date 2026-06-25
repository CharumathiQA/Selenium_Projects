package com.selenium.webLevel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://seleniumbase.io/demo_page");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		WebElement element=driver.findElement(By.id("myTextInput"));
		element.click();
		element.sendKeys("admin");
		element.clear();
		element.sendKeys("Testing");
		System.out.println(element.getTagName());
		System.out.println(element.getAttribute("Type"));
		System.out.println(element.getAttribute("value"));
		System.out.println(element.isDisplayed());
		System.out.println(element.isEnabled());
		System.out.println(element.isSelected());
		

	}

}
