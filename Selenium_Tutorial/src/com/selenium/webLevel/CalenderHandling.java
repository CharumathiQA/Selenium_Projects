package com.selenium.webLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderHandling {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.globalsqa.com/demo-site/datepicker/");

		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());
		
		WebElement frameElement=driver.findElement(By.cssSelector("iframe[src*='datepicker/default.html"));
		driver.switchTo().frame(frameElement);
		
		WebElement element=driver.findElement(By.cssSelector("input#datepicker"));
		element.click();
		
		List<WebElement> tableRows = driver.findElements(By.cssSelector("table.ui-datepicker-calendar>tbody>tr"));		
		
		
		for (WebElement row : tableRows) {

			List<WebElement> tableDatas = row.findElements(By.tagName("td"));

			for (WebElement data : tableDatas) {
				System.out.print(data.getText() + "|");
			}
			System.out.println();

		}
		 
		    for (WebElement row : tableRows) {

			List<WebElement> tableDatas = row.findElements(By.tagName("td"));

			for (WebElement data : tableDatas) {
				String date = data.getText();
				if(date.equalsIgnoreCase("25"))
				{
					data.click();
					break;
				}
			}
			System.out.println();
		}
		
	}
}
		
		
		
		
	


