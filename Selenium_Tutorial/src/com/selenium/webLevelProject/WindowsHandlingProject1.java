package com.selenium.webLevelProject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WindowsHandlingProject1 {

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
        
        
        
        WebElement practicetabelement = driver.findElement(By.xpath("//button[text()='Open Practice Tab']"));
        practicetabelement.click();
        Set<String> allWindowHandles = driver.getWindowHandles();
        ArrayList<String> list=new ArrayList<String>(allWindowHandles);
        driver.switchTo().window(list.get(1));
       
        
        WebElement loginelement = driver.findElement(By.xpath("/html/body/div[1]/div[4]/div[2]/div/a[1]"));
        loginelement.click();
        
        Thread.sleep(3000);

		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());
		
        
        WebElement usernameelement = driver.findElement(By.cssSelector("input[placeholder='Enter your active Email ID / Username']"));
        
        usernameelement.sendKeys("charu@gmail.com");

        Thread.sleep(3000);
        
     
       
        
        
        
        
        
        
      
        
        
        
       
        
        
        
        
        
        
        
        
        
        
        //WebElement windowelement = driver.findElement(By.xpath("//button[text()='Open Practice Tab']"));
        //windowelement.click();
        //Thread.sleep(3000);
        
        //WebElement nextWindowelement = driver.findElement(By.xpath("//button[text()='Open Practice Window']"));
        //nextWindowelement.click();

	}

}
