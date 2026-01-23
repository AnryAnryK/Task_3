import api.MetaDataUserApi;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pojo.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPageTest extends BaseTest {

	@Test
	@Description("вход через кнопку Личный кабинет")
	public void logInButtonPersonalCabinetPositive() throws InterruptedException {

		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.PersonalCabinet();

		LoginPage loginPage = new LoginPage(driver);

		MetaDataUserApi createUserFromApi = new MetaDataUserApi();
		loginPage.logInVoid(createUserFromApi.getEmail(), createUserFromApi.getPassword());

		mainPageConstructor.checkVisibilityPlaceOrderButton();
	}

	@Test
	@Description("вход по кнопке «Войти в аккаунт» на главной")
	public void logInButtonEnterToAccountPositive() {

		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickButtonEnterToAccount();

		LoginPage loginPage = new LoginPage(driver);

		MetaDataUserApi createUserFromApi = new MetaDataUserApi();
		loginPage.logInVoid(createUserFromApi.getEmail(), createUserFromApi.getPassword());

		mainPageConstructor.checkVisibilityPlaceOrderButton();
	}

	@Test
	@Description("вход через кнопку в форме регистрации")
	public void logInButtonEnterFromRegistrationForm() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickButtonEnterToAccount();

		LoginPage loginPage = new LoginPage(driver);
		loginPage.pushRegistrationButton();

		RegistrationPage registrationPage = new RegistrationPage(driver);
		registrationPage.clickButtonEnterFromRegistrationForm();

		MetaDataUserApi createUserFromApi = new MetaDataUserApi();
		loginPage.logInVoid(createUserFromApi.getEmail(), createUserFromApi.getPassword());

		mainPageConstructor.checkVisibilityPlaceOrderButton();
	}

	@Test
	@Description("вход через кнопку в форме восстановления пароля")
	public void logInButtonPasswordRecovery() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickButtonEnterToAccount();

		LoginPage loginPage = new LoginPage(driver);
		loginPage.pushPasswordRecoveryButton();

		PasswordRecoveryPage passwordRecoveryPage = new PasswordRecoveryPage(driver);
		passwordRecoveryPage.setEmail();
		passwordRecoveryPage.recoverPasswordButton();

		String actualResult = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(passwordRecoveryPage.enterCodeFromLetter())).getText();

		assertEquals("Введите код из письма", actualResult);
	}

	@Test
	@Description("переход из «Личного кабинета» по клику на «Конструктор»")
	public void logInFromPersonalCabinetToConstructorButtonPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.PersonalCabinet();

		LoginPage loginPage = new LoginPage(driver);

		MetaDataUserApi createUserFromApi = new MetaDataUserApi();
		loginPage.logInVoid(createUserFromApi.getEmail(), createUserFromApi.getPassword());

		mainPageConstructor.checkVisibilityPlaceOrderButton();

		mainPageConstructor.clickConstructorButton();
		String actualResult2 = driver.findElement(mainPageConstructor.buildBurgerButton()).getText();
		assertEquals("Соберите бургер", actualResult2);
	}

	@Test
	@Description("переход из «Личного кабинета» по клику на логотип Stellar Burgers")
	public void logInFromPersonalCabinetToLogotypeButtonPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.PersonalCabinet();

		LoginPage loginPage = new LoginPage(driver);
		MetaDataUserApi createUserFromApi = new MetaDataUserApi();
		loginPage.logInVoid(createUserFromApi.getEmail(), createUserFromApi.getPassword());

		mainPageConstructor.checkVisibilityPlaceOrderButton();

		mainPageConstructor.clickLogotypeButton();
		String actualResult2 = driver.findElement(mainPageConstructor.buildBurgerButton()).getText();
		assertEquals("Соберите бургер", actualResult2);
	}

	@Test
	@Description("проверка выхода по кнопке «Выйти» в личном кабинете")
	// предваряя ваш вопрос: да, без стольких ожиданий обойтись не удалось - либо компьютер мой быстро работает, либо ресурс ваш - слишком медленно

	public void clickExitButtonFromPersonalCabinetPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.PersonalCabinet();

		LoginPage loginPage = new LoginPage(driver);
		MetaDataUserApi createUserFromApi = new MetaDataUserApi();
		loginPage.logInVoid(createUserFromApi.getEmail(), createUserFromApi.getPassword());

		mainPageConstructor.checkVisibilityPlaceOrderButton();

		mainPageConstructor.PersonalCabinet();

		PersonalAccount personalAccount = new PersonalAccount(driver);
		WebElement element2 = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(personalAccount.locatorExitButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element2);

		personalAccount.logOut();


		WebElement element3 = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(loginPage.locatorEnterField));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element3);

		String actualResult2 = driver.findElement(loginPage.locatorEnterField).getText();
		assertEquals("Войти", actualResult2);
	}

	@Test
	@Description("Раздел «Конструктор», проверка перехода к разделу «Соусы»")
	public void checkTransitionToSaucesPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickSaucesButton();

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.clickSaucesButton()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);

		String actualResult = driver.findElement(mainPageConstructor.clickSaucesButton()).getText();
		assertEquals("Соусы", actualResult);

		boolean actualResult2 = driver.findElement(mainPageConstructor.checkLocatorBunsSaucesToppingsButtons()).isEnabled();
		assertTrue(actualResult2);
	}

	@Test
	@Description("Раздел «Конструктор», проверка перехода к разделу «Начинки»")
	public void checkTransitionToToppingsPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickToppingsButton();

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.clickToppingsButton()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);

		String actualResult = driver.findElement(mainPageConstructor.clickToppingsButton()).getText();
		assertEquals("Начинки", actualResult);

		boolean actualResult2 = driver.findElement(mainPageConstructor.checkLocatorBunsSaucesToppingsButtons()).isEnabled();
		assertTrue(actualResult2);
	}

	@Test
	@Description("Раздел «Конструктор», проверка перехода к разделу «Булки»")
	public void checkTransitionToBunsPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickToppingsButton();
		mainPageConstructor.clickBunsButton();

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.clickBunsButton()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);

		String actualResult = driver.findElement(mainPageConstructor.clickBunsButton()).getText();
		assertEquals("Булки", actualResult);

		boolean actualResult2 = driver.findElement(mainPageConstructor.checkLocatorBunsSaucesToppingsButtons()).isEnabled();
		assertTrue(actualResult2);
	}
}
