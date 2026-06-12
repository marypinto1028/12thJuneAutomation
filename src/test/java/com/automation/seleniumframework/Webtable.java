package com.automation.seleniumframework;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Webtable {

	public static void main(String[] args) {
		
		
	//	#tablepress-1 .row-4  .column-2
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
	//String OS=driver.findElement(By.cssSelector("#tablepress-1 .row-4  .column-2")).getText();
	//	System.out.println(OS);
	//	get all rows
	//	List<WebElement> rows =driver.findElements(By.xpath("//table[@id='tablepress-1']//tr"));
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='tablepress-1']//tr"));
		for(WebElement r:rows)
		{
			System.out.println(r.getText());
		}
	List<WebElement>macRow= driver.findElements(By.cssSelector("#tablepress-1 .row-4"));
	for(WebElement e:macRow)
	{
		String RowData=e.getText();
		System.out.println(RowData);
	}
	}

	}

