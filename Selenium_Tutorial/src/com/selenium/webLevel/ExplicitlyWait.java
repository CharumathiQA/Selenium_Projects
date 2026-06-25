package com.selenium.webLevel;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitlyWait {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	    WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://chercher.tech/practice/explicit-wait-sample-selenium-webdriver");
		 
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		WebElement element = driver.findElement(By.cssSelector("button#alert"));
		element.click();
		
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alt = driver.switchTo().alert();
		
		System.out.println(alt.getText());
		
		alt.accept();
		
		WebElement textElement = driver.findElement(By.cssSelector("h2.target-text"));
		
		System.out.println(textElement.getText());
		
		driver.findElement(By.cssSelector("button#populate-text")).click();
		
		wait.until(ExpectedConditions.textToBe(By.cssSelector("h2.target-text"), "Selenium Webdriver"));
		
		WebElement afterClickTextElement = driver.findElement(By.cssSelector("h2.target-text"));
		
		System.out.println(afterClickTextElement.getText());

	}

}
