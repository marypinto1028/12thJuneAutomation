package com.automation.seleniumframework;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebtableSize {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		// row count using xpath
		// int rowCount
		// driver.findElements(By.xpath("//*[@id='tablepress-1']//tbody//tr")).size();
		List<WebElement> rowCount = driver.findElements(By.cssSelector("#tablepress-1 tbody tr"));
		System.out.println("The number of rows: " + rowCount.size());
		// column count using xpath
		int colCount = driver.findElements(By.xpath("//*[@id='tablepress-1']//th")).size();
		System.out.println("The number of col: " + colCount);
		driver.quit();

	}

}
