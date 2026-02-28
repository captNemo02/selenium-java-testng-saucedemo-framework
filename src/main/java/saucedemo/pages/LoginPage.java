package saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import saucedemo.core.BasePage;

public class LoginPage extends BasePage {
	private final By username = By.id("user-name");
	private final By passwored = By.id("password");
	private final By btnLogin = By.id("login-button");
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	public void goTo(String url) {
		driver.get(url);
	}
	
	public void iniciarSesionCredenciales(String user, String pass) {
		write(username, user);
		write(passwored, pass);
	}
	
	public void btnIniciarSesion() {
		click(btnLogin);
	}
	
}
