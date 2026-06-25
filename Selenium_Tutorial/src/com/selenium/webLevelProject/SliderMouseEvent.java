package com.selenium.webLevelProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class SliderMouseEvent {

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
		
        driver.findElement(By.xpath("//p[text()='Mouse Events']")).click();
        
        WebElement element=driver.findElement(By.xpath("//input[@type='range']"));
        
        Actions act=new Actions(driver);
        act.dragAndDropBy(element, 80, 0).perform();
        Thread.sleep(2000);
        
        element.click();

	}

}
