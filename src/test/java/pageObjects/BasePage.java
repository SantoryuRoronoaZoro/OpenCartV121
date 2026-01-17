package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class BasePage {

	WebDriver driver;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}