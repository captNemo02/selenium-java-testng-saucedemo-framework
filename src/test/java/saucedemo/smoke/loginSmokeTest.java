package saucedemo.smoke;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basetest.BaseTest;
import saucedemo.pages.LoginPage;

public class loginSmokeTest extends BaseTest {
	
	@Test
	public void login_valido_muestra_inventory() {
		LoginPage login = new LoginPage(driver);
		login.goTo("https://www.saucedemo.com/");
		login.iniciarSesionCredenciales("standard_user", "secret_sauce");
		login.btnIniciarSesion();
		Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"), "No se redirigio a la ventana inventory");
	}
	
}
