package com.selenium.webLevelProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SuggesstionsHandling {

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
        
        WebElement element=driver.findElement(By.xpath("//p[text()='Suggestion List']"));
        element.click();
        
        WebElement staticsuggesstion =driver.findElement(By.cssSelector("input#static-country-input"));
        staticsuggesstion.sendKeys("Ind");
        
        List<WebElement> suggestionlist=driver.findElements(By.cssSelector("ul#static-country-dropdown>li>div>div>p:first-of-type"));
        for(WebElement aa:suggestionlist) {
        	System.out.println(aa.getText());
        }
        
        for(WebElement aa:suggestionlist ) {
        	if(aa.getText().equalsIgnoreCase("India")) {
        		aa.click();
        		break;
        	}
        }
        List<WebElement> dynsuggestionlist=driver.findElements(By.cssSelector("ul#dynamic-country-dropdown>li>div>div>p:first-of-type"));
        for(WebElement aa:dynsuggestionlist) {
        	System.out.println(aa.getText());
        }
        
        for(WebElement aa:dynsuggestionlist ) {
        	if(aa.getText().equalsIgnoreCase("Australia")) {
        		aa.click();
        		break;
        	}
        }
        
        
        
        
        
        
        
        
        
        
        	}

	} 
        
        
       
        
      
        
        
 