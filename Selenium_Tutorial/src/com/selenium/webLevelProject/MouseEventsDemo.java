package com.selenium.webLevelProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class MouseEventsDemo {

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
		
		Actions act=new Actions(driver);
		
        driver.findElement(By.xpath("//button[@data-slot='dialog-close']")).click();
		
		driver.findElement(By.xpath("//p[text()='Mouse Events']")).click();
		
		WebElement element = driver.findElement(By.xpath("//button[text()='Click']"));
		element.click();
		Thread.sleep(3000);
		
		
		WebElement rightClick=driver.findElement(By.xpath("//button[text()='Right Click']"));
		act.contextClick(rightClick).perform();
		Thread.sleep(3000);
		
		WebElement doubleClickElement = driver.findElement(By.xpath("//button[text()='Double Click']"));
		act.doubleClick(doubleClickElement).perform();
		
		
		
		

	}

}
