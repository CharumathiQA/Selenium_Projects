package com.selenium.webLevel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
		
		WebElement element=driver.findElement(By.id("iFrame"));
		element.click();
		
		//driver.switchTo().frame(2);//index way
		//driver.switchTo().frame("globalSqa");// name or id value way
		
        driver.switchTo().frame(driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/div/div/div[2]/div/div/div[3]/p/iframe")));
		
        WebElement searchbar=driver.findElement(By.id("s"));
		searchbar.sendKeys("admin");
		driver.switchTo().defaultContent();
		
		WebElement searchbarMainPage = driver.findElement(By.id("s"));
		searchbarMainPage.sendKeys("admin");
		
		
		

	}

}
