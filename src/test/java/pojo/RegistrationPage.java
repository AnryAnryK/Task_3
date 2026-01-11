package pojo;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegistrationPage {

	WebDriver driver;
	WebElement element;

//Страница Формы регистрации - сюда попадают через Страницу https://stellarburgers.education-services.ru/login авторизации/входа (ввода Email и Пароль)  через кнопку "Вы — новый пользователь?" - "Зарегистрироваться"

	//Локатор кнопки "Войти"
	private final By locatorButtonEnterFromRegistrationForm = By.xpath(".//*[@class='Auth_link__1fOlj']");

	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
	}

	@Step("нажать на кнопку Войти")
	public void clickButtonEnterFromRegistrationForm() {
		driver.findElement(locatorButtonEnterFromRegistrationForm).click();
	}
}
