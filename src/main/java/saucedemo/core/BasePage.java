package saucedemo.core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BasePage {
	protected final WebDriver driver;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
	}
	
	//metodo para encontrar etiqueta
	protected WebElement find(By locator) {
		return Waits.wait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	//metodo para hacer click
	protected void click(By locator) {
		Waits.wait(driver).until(ExpectedConditions.elementToBeClickable(locator)).click();;
	}
	
	//metodo para pasar el mouse por un selecctor pero no hacer click
	protected void hover(By locator) {
		WebElement a= find(locator);
		Actions action = new Actions(driver);
		action.moveToElement(a).perform();
	}
	
	//metodo para escribir en un input
	protected void write(By locator, String text) {
		find(locator).sendKeys(text);
	}
	
}
