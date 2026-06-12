package com.automation.seleniumframework;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WebtableSizecolrow {

	public static void main(String[] args) {
// rows and column size
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		List<WebElement> rows =driver.findElements(By.xpath("//table[@id='tablepress-1']//tr"));
		List<WebElement> cols= driver.findElements(By.xpath("//table[@id='tablepress-1']//th"));
				System.out.println(rows.size());
			System.out.println(cols.size());
				//table id = "tablepress-1"
		
	}

}
