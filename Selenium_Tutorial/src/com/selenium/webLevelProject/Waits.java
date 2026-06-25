package com.selenium.webLevelProject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {

    public static void main(String[] args) throws InterruptedException {
        ChromeOptions opt = new ChromeOptions();
        opt.addArguments("--disable-notifications");

        WebDriver driver = new ChromeDriver(opt);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://automation-practice-theta.vercel.app/");

        System.out.println( driver.getTitle());
        System.out.println(driver.getCurrentUrl());

        driver.findElement(By.xpath("//button[@data-slot='dialog-close']")).click();
        driver.findElement(By.xpath("//p[text()='Waits']")).click();
        
        WebElement name =driver.findElement(By.cssSelector("input#implicit-name-input"));
        name.sendKeys("Suhana");
        
        WebElement email =driver.findElement(By.cssSelector("input#implicit-email-input"));
        email.sendKeys("Suhana@gmail.com");
        
        WebElement submit =driver.findElement(By.cssSelector("button#implicit-submit-button"));
        submit.click();
        
        //=======Explicit=======
        //openAlert
        
        WebElement openAlert=driver.findElement(By.xpath("//button[text()='Open Alert']"));
        
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView();",openAlert);
     
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        
        js.executeScript("arguments[0].click();",openAlert);
        
        wait.until(ExpectedConditions.alertIsPresent());
        
        Alert alt=driver.switchTo().alert();
        
        System.out.println(alt.getText());
        
        alt.accept();
        
        //========changeText========
        
        WebElement changetext=driver.findElement(By.xpath("//button[text()='Change Text']"));
        
        js.executeScript("arguments[0].click();", changetext);
        
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        changetext.click();
        
        wait1.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//p[@id='delayed-text-value']"), "Selenium WebDriver"));
        
        System.out.println("Text Changed Successfully!...");
        
        //display button
        
        WebElement displaybutton=driver.findElement(By.xpath("//button[text()='Display Button']"));
        
        displaybutton.click();
        
        WebElement newButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='New Button']")));
        
        newButton.click();
        
        System.out.println("New Button clicked Successfully....");
        
        //Delayed enable button
        
        WebElement enableButton=driver.findElement(By.xpath("//button[text()='Enable Button']"));
        
        js.executeScript("arguments[0].click();",enableButton);
        
        System.out.println(enableButton.getLocation());
        
        System.out.println(enableButton.getSize());
        
        System.out.println("Delayed Enabled runs Successfully....");
        
        //Delayed Check box
        
        WebElement checkBox=driver.findElement(By.xpath("//button[text()='Check Checkbox']"));
        
        js.executeScript("arguments[0].click();",checkBox);
        
        System.out.println(checkBox.getLocation());
        
        System.out.println(checkBox.getSize());
        
        System.out.println("Checkbox selected Successfully....");
        
        
        
        

        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
       
        
       
        
        
        
        
       
     
    }
}
