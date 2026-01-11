package pojo;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PasswordRecoveryPage {

	WebDriver driver;
	WebElement element;

	String email;

//Страница Формы восстановления пароля
	//Локатор строки "Email"
	private final By locatorEmailPasswordRecoveryPage = By.xpath(".//*[@class='text input__textfield text_type_main-default']");

	//Локатор кнопки "Восстановить"
	private final By locatorButtonRecover = By.xpath(".//*[@class='button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_medium__3zxIa']");

	//Локатор строки "Введите код из письма"
	private final By locatorEnterCodeFromLetter = By.xpath(".//*[text()='Введите код из письма']");
	//private final By locatorEnterCodeFromLetter = By.xpath(".//*[@class='input pr-6 pl-6 input_type_text input_size_default']");



	public PasswordRecoveryPage(WebDriver driver) {
		this.driver = driver;
	}

	@Step("ввести Email")
	public void setEmail(){
		driver.findElement(locatorEmailPasswordRecoveryPage).sendKeys("uiemail1127@mail.com");
	}

	@Step("нажать на кнопку Восстановить")
	public void recoverPasswordButton(){
		driver.findElement(locatorButtonRecover).click();
	}

	@Step("поле Введите код из письма")
	public By enterCodeFromLetter(){
		return locatorEnterCodeFromLetter;

	}
}
