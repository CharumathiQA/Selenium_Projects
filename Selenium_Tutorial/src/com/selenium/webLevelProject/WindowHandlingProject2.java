package com.selenium.webLevelProject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WindowHandlingProject2 {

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
		
        driver.findElement(By.xpath("//button[@data-slot='dialog-close']")).click();
        
        WebElement element = driver.findElement(By.xpath("//p[text()='Windows']"));
        element.click();
        
        Set<String> allWindowHandles = driver.getWindowHandles();
        ArrayList<String> list=new ArrayList<String>(allWindowHandles);
        driver.switchTo().window(list.get(0));
        Thread.sleep(3000);
        
        WebElement practicewindowelement = driver.findElement(By.xpath("//button[text()='Open Practice Window']"));
        practicewindowelement.click();
      
        Thread.sleep(3000);
        
        
        

	}

}
