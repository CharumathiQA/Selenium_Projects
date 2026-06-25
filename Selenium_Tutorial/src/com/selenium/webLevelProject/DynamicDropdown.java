package com.selenium.webLevelProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class DynamicDropdown {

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
		
		driver.findElement(By.xpath("//p[text()='Dropdown']")).click();
		
		WebElement element=driver.findElement(By.xpath("//button[text()='Load Options']"));
		element.click();
		
	    WebElement dropelement=driver.findElement(By.xpath("/html/body/div[2]/div/div[3]/select"));
	    
	    Select slt=new Select(dropelement);
	    slt.selectByIndex(3);
	    Thread.sleep(30);
	    slt.selectByVisibleText("AWS Cloud Testing");
	    Thread.sleep(30);
	    
	    List<WebElement> options = slt.getOptions();
		System.out.println(slt.getOptions());
		for(WebElement aa:options){
			System.out.println(aa.getText());

		}

	    
	       
	}

}
