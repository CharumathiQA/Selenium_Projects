package com.selenium.webLevelProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MultipleCheckBox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://automation-practice-theta.vercel.app/");
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
        driver.findElement(By.xpath("//button[@data-slot='dialog-close']")).click();
        WebElement element = driver.findElement(By.xpath("//p[text()='Checkbox']"));
        element.click();
        
        WebElement selectelement=driver.findElement(By.xpath("//button[text()='Select All']"));
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();", selectelement);
        
        Thread.sleep(3000);
        
        WebElement unselectelement=driver.findElement(By.xpath("//button[text()='Unselect All']"));
        JavascriptExecutor js1=(JavascriptExecutor)driver;
        js1.executeScript("arguments[0].click();", unselectelement);
        unselectelement.click();
        
        Thread.sleep(3000);
        
        
		
		
		

	}

}
