package com.selenium.webLevel;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingToClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        
		WebElement emailfield=driver.findElement(By.name("login"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].value=('admin@mail.com')", emailfield);
		Thread.sleep(3000);
		
		js.executeScript("arguments[0].value=('charu@mail.com')", emailfield);
		
		WebElement loginButton=driver.findElement(By.name("proceed"));
		
		js.executeScript("arguments[0].click()",loginButton);
		
		
	}

}
