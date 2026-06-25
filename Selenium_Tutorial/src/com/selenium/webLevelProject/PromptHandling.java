package com.selenium.webLevelProject;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PromptHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://automation-practice-theta.vercel.app/");
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        
        driver.findElement(By.xpath("//p[text()='Alerts']")).click();
        
        
        WebElement promptButton=driver.findElement(By.id("prompt-alert-button"));
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();", promptButton);
        Thread.sleep(3000);
        Alert alert = driver.switchTo().alert();
        alert.sendKeys("Charumathi");
        alert.accept();

        

        
        
        
       

        
        
        
    
      
    
       
       
	}

}
