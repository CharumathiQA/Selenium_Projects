package com.selenium.webLevelProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropdown {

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
		
		WebElement multiselectElement=driver.findElement(By.cssSelector("select[multiple].w-full"));
		
		Select multiselect=new Select(multiselectElement);
		multiselect.selectByVisibleText("Java");
		multiselect.selectByVisibleText("Python");
		multiselect.selectByIndex(2);
		Thread.sleep(2000);
		multiselect.deselectByVisibleText("Python");
		List<WebElement> options = multiselect.getOptions();
		System.out.println(multiselect.getOptions());
		for(WebElement aa:options){
			System.out.println(aa.getText());

		}

		
		System.out.println("Selected Options");
		for(WebElement aa:multiselect.getAllSelectedOptions()) {
			System.out.println(aa.getText());
			
		
	}
	

	}

}
