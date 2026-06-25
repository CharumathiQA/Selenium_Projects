package com.selenium.webLevelProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Frames {

    public static void main(String[] args) throws InterruptedException {
        ChromeOptions opt = new ChromeOptions();
        opt.addArguments("--disable-notifications");

        WebDriver driver = new ChromeDriver(opt);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://automation-practice-theta.vercel.app/");

        System.out.println( driver.getTitle());
        System.out.println(driver.getCurrentUrl());

        
        driver.findElement(By.xpath("//button[@data-sl public static void main(String[] argsot='dialog-close']")).click();
        driver.findElement(By.xpath("//p[text()='Frames']")).click();
        
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='single-frame-iframe']")));
        
        WebElement EmpField=driver.findElement(By.xpath("//input[@placeholder='Enter employee ID']"));
        EmpField.sendKeys("Suhana");
        
        WebElement searchbutton=driver.findElement(By.xpath("//button[@id='singleFrameSubmitBtn']"));
        searchbutton.click();
        
        WebElement result=driver.findElement(By.xpath("//p[@id='singleFrameResult']"));
        System.out.println("Result : " +result.getText());
        driver.switchTo().defaultContent();

       JavascriptExecutor js=(JavascriptExecutor)driver;
       js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
       
       driver.switchTo().frame("nested-parent-frame-iframe");
       driver.switchTo().frame("nestedChildFrame");
       //driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='nested-parent-frame-iframe']")));
       //driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='nestedChildFrame']")));
       WebElement inputfield = driver.findElement(By.xpath("//input[@placeholder='Enter framework name']"));
       inputfield.sendKeys("Selenium WebDriver");
       

       
       
       
       
       
       

       
		

       

        
        
        
        
        
        
        
       
     
    }
}
