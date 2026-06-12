package com.automation.seleniumframework;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class FirstTest {

	public static void main(String[] args) {
	      // Step 1: Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
 
		
WebDriver driver=new ChromeDriver();
driver.get("https://www.google.com");
	String title =driver.getTitle();
System.out.println(title);
System.out.println("Test Pass");
		//driver.quit();
	
	
	}

}
