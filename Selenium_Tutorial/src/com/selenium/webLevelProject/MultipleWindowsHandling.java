package com.selenium.webLevelProject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MultipleWindowsHandling {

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
        
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,3000)");
        
        driver.findElement(By.xpath("/html/body/main/section/section[3]/div[1]/button[1]")).click();
        
        driver.findElement(By.xpath("/html/body/main/section/section[3]/div[1]/button[2]")).click();
        
        driver.findElement(By.xpath("/html/body/main/section/section[3]/div[1]/button[3]")).click();
        
        driver.findElement(By.xpath("/html/body/main/section/section[3]/div[1]/button[4]")).click();
        
        Set<String> allWindowHandles = driver.getWindowHandles();
        ArrayList<String> alllist = new ArrayList<String>(allWindowHandles);
        
        System.out.println(alllist.size());
        
        for(String aa:alllist) {
        	driver.switchTo().window(aa);
        	System.out.println(driver.getTitle());
        	System.out.println(driver.getCurrentUrl());
        }
        
        
	}
	}


