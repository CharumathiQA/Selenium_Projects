package com.selenium.browserLevel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class Headless {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeOptions opt=new EdgeOptions();
		opt.addArguments("--headless");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.co.in");
		String title=driver.getTitle();
		System.out.println("title");
		String currentUrl=driver.getCurrentUrl();
		System.out.println(currentUrl);
		
	}

}

