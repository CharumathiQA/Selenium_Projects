package com.selenium.webLevelProject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AlertHandling {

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
		
		driver.findElement(By.xpath("//p[text()='Alerts']")).click();
		
		WebElement element=driver.findElement(By.xpath("//button[text()='Click for Alert']"));
		element.click();
		Alert alt=driver.switchTo().alert();
		System.out.println(alt.getText());
	    alt.accept();
	   
	   
  }

}
