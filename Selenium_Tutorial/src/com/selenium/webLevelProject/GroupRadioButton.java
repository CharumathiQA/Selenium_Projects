package com.selenium.webLevelProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class GroupRadioButton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		
		WebDriver driver=new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://automation-practice-theta.vercel.app/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
        driver.findElement(By.xpath("//button[@data-slot='dialog-close']")).click();
        WebElement element = driver.findElement(By.xpath("//p[text()='Radio Button']"));
        element.click();
        
       WebElement buttonelement = driver.findElement(By.cssSelector("input#playwright-framework-radio"));
       JavascriptExecutor js=(JavascriptExecutor)driver;
       js.executeScript("arguments[0].click()", buttonelement);
       buttonelement.click();
       
       System.out.println(buttonelement.getText());
        
	}

}
