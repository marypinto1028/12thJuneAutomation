package com.automation.seleniumframework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Webtable1 {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		//getting the data of entire row 3
	WebElement row=driver.findElement(By.xpath("//*[@id='tablepress-1']//tbody/tr[3]"));
	//printing the text from row 3
		System.out.println(row.getText());
	int RowCount=driver.findElements(By.xpath("//*[@id='tablepress-1']//tr")).size();
	int ColumnCount=driver.findElements(By.xpath("//*[@id='tablepress-1']//th")).size();
			System.out.println(RowCount);
			System.out.println(ColumnCount);
		WebElement macRow=	driver.findElement(By.xpath("//*[@id='tablepress-1']//tbody/tr[td ='mac']"));
System.out.println("mac row is: " +macRow.getText());

driver.close();
	}

}
