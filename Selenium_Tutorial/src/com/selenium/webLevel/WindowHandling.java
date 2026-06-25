package com.selenium.webLevel;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://vinothqaacademy.com/multiple-windows/");

		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());

		WebElement newWindowElement = driver.findElement(By.xpath("//button[text()='New Browser Tab']"));
		newWindowElement.click();
		
		Set<String> allWindows = driver.getWindowHandles();
		
		ArrayList<String> list=new ArrayList<String>(allWindows);
		
		driver.switchTo().window(list.get(1));
		
		Thread.sleep(3000);

		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());
		
		WebElement nameField = driver.findElement(By.cssSelector("input#nameInput"));
		
		nameField.sendKeys("tester");
		
		driver.switchTo().window(list.get(0));

	}

}
