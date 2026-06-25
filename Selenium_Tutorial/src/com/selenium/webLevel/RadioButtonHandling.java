package com.selenium.webLevel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://seleniumbase.io/demo_page");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		WebElement element=driver.findElement(By.id("radioButton2"));
		System.out.println(element.isDisplayed());
		System.out.println(element.isEnabled());
		boolean selected=element.isSelected();
		if(!selected)
		{
			element.click();
		}
		boolean afterSelected = element.isSelected();//true
		System.out.println(afterSelected);//true
     }

}
