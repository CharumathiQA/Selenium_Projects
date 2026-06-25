package com.selenium.webLevel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa?src=gain_lose");
        System.out.println(driver.getTitle());
        
        System.out.println(driver.getCurrentUrl());
        
        List<WebElement> tableRows = driver.findElements(By.cssSelector("table.data>dataTable>tbody>tr"));
        
        for(WebElement row:tableRows) {
        	
        List<WebElement> tableDatas=row.findElements(By.tagName("td"));
        
        for(WebElement data:tableDatas) {
        	System.out.print(data.getText()+"|");
        }
        
        System.out.println();
        }
        	
        	
        }
        
        
	

}
