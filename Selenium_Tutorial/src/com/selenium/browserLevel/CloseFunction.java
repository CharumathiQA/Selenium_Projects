package com.selenium.browserLevel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseFunction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.co.in");
        driver.switchTo().newWindow(WindowType.TAB).navigate().to("https://www.google.co.in");
		
		driver.close();
		


	}

}
