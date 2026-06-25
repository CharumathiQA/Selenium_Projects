package com.selenium.webLevel;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;


public class ScrollingToElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.rediff.com/w3c/policy.html");

		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());
		 driver.findElement(By.partialLinkText("cookiecentral"));
		
		JavascriptExecutor js=(	JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,3000)");
		

	}

}
