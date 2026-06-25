package com.selenium.webLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
	    System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		WebElement element=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/div/div/div[2]/div/div/div/p/select"));
		
		Select sel=new Select(element);
		
		sel.selectByIndex(8);
		Thread.sleep(2000);
		sel.selectByValue("BRA");
		Thread.sleep(2000);
		sel.selectByVisibleText("India");
	
		List<WebElement> options = sel.getOptions();
		
		System.out.println(options.size());
		
		for (WebElement aa : options) {
			System.out.println(aa.getText());
		}
	}

}
