package org.struggleisreal;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {
	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://trytestingthis.netlify.app/");
		
		WebElement object = driver.findElement(By.id("option"));
		object.click();
		
		Select selectobject = new Select(object);
		
		selectobject.selectByIndex(1);
		selectobject.selectByValue("option 2");
		selectobject.selectByContainsVisibleText("Option 3");
		
		Thread.sleep(2000);
		
		List <WebElement> alloptions = driver.findElements(By.id("option"));
		
		for (WebElement option : alloptions) {
			System.out.println(option.getText());
			
			driver.quit();
		}
		
		
		
			
		
	}
	
		
	}


