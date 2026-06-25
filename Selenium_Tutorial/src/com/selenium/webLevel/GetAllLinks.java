package com.selenium.webLevel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAllLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://seleniumbase.io/demo_page");
		 
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		List<WebElement> aTag=driver.findElements(By.tagName("a"));
		System.out.println("Total Links present in this webPage-"+aTag.size());
        for(WebElement aa:aTag) {
        	System.out.println(aa.getText()+"--->"+aa.getAttribute("href"));
        }

	}

}
