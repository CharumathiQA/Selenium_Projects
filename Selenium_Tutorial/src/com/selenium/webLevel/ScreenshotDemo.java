package com.selenium.webLevel;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        WebElement element=driver.findElement(By.className("signin-btn"));

		TakesScreenshot ts = (TakesScreenshot) driver;// type casting

		File screenshotAs = ts.getScreenshotAs(OutputType.FILE);// screenshot capture

		File to = new File("C:\\Users\\INFOMATS ADMIN\\Desktop\\screenshot\\screen.png");// save location create

		FileHandler.copy(screenshotAs, to);// from to to
		
		element.click();

		Alert alt = driver.switchTo().alert();

		System.out.println(alt.getText());

		alt.accept();

	}


	}


