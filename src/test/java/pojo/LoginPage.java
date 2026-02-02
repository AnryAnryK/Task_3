package pojo;

import api.MetaDataUserApi;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends MetaDataUserApi {
	WebDriver driver;

	MetaDataUserApi createUserFromApi = new MetaDataUserApi();

	private final String email1 = "uiemail1127@mail.com";
	private final String password1 = "uiemail1127@mail";


//Страница авторизации/входа (ввода Email и Пароль)

	//Локатор поля "Email" на Странице авторизации/входа
	private final By locatorEmailField = By.xpath("(.//*[@class='text input__textfield text_type_main-default'])[1]");

	//Локатор поля "Пароль" на Странице авторизации/входа
	private final By locatorPasswordField = By.xpath("(.//*[@class='text input__textfield text_type_main-default'])[2]");

	//Локатор кнопки "Войти" на Странице авторизации/входа
	private final By locatorEnterField = By.xpath(".//*[text()='Войти']");

	//Локатор href "Зарегистрироваться" на Странице авторизации/входа
	private final By locatorRegistrationField = By.xpath("(.//*[@class='Auth_link__1fOlj'])[1]");

	//Локатор href "Восстановить пароль" на Странице авторизации/входа
	private final By locatorRecoverPasswordField = By.xpath("(.//*[@class='Auth_link__1fOlj'])[2]");


	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	@Step("кликнуть по полю Email")
	public void setEmail() {
		driver.findElement(locatorEmailField).sendKeys(email1);
//		driver.findElement(locatorEmailField).sendKeys(createUserFromApi.getEmail());
	}

	@Step("кликнуть по полю Пароль")
	public void setPassword() {
		driver.findElement(locatorPasswordField).sendKeys(password1);
//		driver.findElement(locatorPasswordField).sendKeys(createUserFromApi.getPassword());
	}

	@Step("кликнуть по полю Войти")
	public By pushEnterButton() {
		return locatorEnterField;
	}

	@Step("кликнуть по полю Войти")
	public void clockEnterButton() {
		driver.findElement(locatorEnterField).click();;
	}

	@Step("кликнуть по кнопке Зарегистрироваться")
	public void pushRegistrationButton() {
		driver.findElement(locatorRegistrationField).click();
	}

	@Step("кликнуть по кнопке Восстановить пароль")
	public void pushPasswordRecoveryButton() {
		driver.findElement(locatorRecoverPasswordField).click();
	}

	@Step("ввести Email, Пароль и нажать на кнопку Войти")
	public void logInVoid(String email1, String password1) {
		setEmail();
		setPassword();
		clockEnterButton();
	}
}
