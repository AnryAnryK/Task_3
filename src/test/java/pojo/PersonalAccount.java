package pojo;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PersonalAccount {

	WebDriver driver;
	WebElement element;

//Страница Личного кабинета

	//Локатор кнопки "Выход"
	public final By locatorExitButton = By.xpath(".//*[contains(text(),'Выход')]");
	//private final By locatorExitButton = By.xpath("(.//*[@class='Account_listItem__35dAP'])[3]");
	//private final By locatorExitButton = By.xpath(".//button[text()='Выход']");

	//Локатор кнопки "Конструктор"
	private final By locatorConstructorButton = By.xpath("(.//*[@class='AppHeader_header__linkText__3q_va ml-2'])[1]");  // вообще он полностью аналогичен локатору locatorConstructorButton  из class MainPageConstructor

	public PersonalAccount(WebDriver driver) {
		this.driver = driver;
	}

	@Step("нажать на кнопку Выход")
	public void logOut() {
		driver.findElement(locatorExitButton).click();
	}
}
