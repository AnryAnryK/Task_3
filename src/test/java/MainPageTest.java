import io.qameta.allure.Description;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pojo.*;

import java.time.Duration;

import static java.lang.Thread.sleep;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class MainPageTest {

	WebDriver driver;
	WebElement element;

	@BeforeEach
	public void setUp() throws InterruptedException {

//		String browserName = System.getProperty("browser", "yandex");   //эта конструкция не работает, поэтому использую другую в строках 37 и 38

		Browser browser = new Browser();
//		driver = browser.getWebDriver(browserName);

//		driver = browser.getWebDriver("chrome"); //для запуска тестов в Хром.Браузере
		driver = browser.getWebDriver("yandex"); //для запуска тестов в Яндекс.Браузере

		driver.manage().window().maximize(); // у меня эта конструкция работает, но бывает, что падает, поэтому вместо этого со 100% работоспособностью можно использовать вариант ниже со строки 43 по 50 включительно

//      Безопасное управление окном
//		try {
//			driver.manage().window().maximize();
//		} catch (Exception e) {
//			// Игнорируем ошибку maximize, продолжаем тест
//			System.out.println("Maximize failed: " + e.getMessage());
//		}
//
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://stellarburgers.education-services.ru/");
	}

	@AfterEach
	public void tearDown() {
		driver.quit();
	}


	@Test
	@Description("вход через кнопку Личный кабинет")
	public void logInButtonPersonalCabinetPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.PersonalCabinet();

		LoginPage loginPage = new LoginPage(driver);
		loginPage.logInVoid("uiemail1127@mail.com", "uiemail1127@mail");

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorPlaceAnOrderButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);

		String actualResult = driver.findElement(mainPageConstructor.locatorPlaceAnOrderButton).getText();
		assertEquals("Оформить заказ", actualResult);
	}

	@Test
	@Description("вход по кнопке «Войти в аккаунт» на главной")
	public void logInButtonEnterToAccountPositive() {

		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickButtonEnterToAccount();

		LoginPage loginPage = new LoginPage(driver);
		loginPage.logInVoid("uiemail1127@mail.com", "uiemail1127@mail");

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorPlaceAnOrderButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
		String actualResult = driver.findElement(mainPageConstructor.locatorPlaceAnOrderButton).getText();
		assertEquals("Оформить заказ", actualResult);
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

		loginPage.logInVoid("uiemail1127@mail.com", "uiemail1127@mail");

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorPlaceAnOrderButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
		String actualResult = driver.findElement(mainPageConstructor.locatorPlaceAnOrderButton).getText();
		assertEquals("Оформить заказ", actualResult);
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
		loginPage.logInVoid("uiemail1127@mail.com", "uiemail1127@mail");

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorPlaceAnOrderButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
		String actualResult = driver.findElement(mainPageConstructor.locatorPlaceAnOrderButton).getText();
		assertEquals("Оформить заказ", actualResult);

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
		loginPage.logInVoid("uiemail1127@mail.com", "uiemail1127@mail");

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorPlaceAnOrderButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
		String actualResult = driver.findElement(mainPageConstructor.locatorPlaceAnOrderButton).getText();
		assertEquals("Оформить заказ", actualResult);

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
		loginPage.logInVoid("uiemail1127@mail.com", "uiemail1127@mail");

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorPlaceAnOrderButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
		String actualResult = driver.findElement(mainPageConstructor.locatorPlaceAnOrderButton).getText();
		assertEquals("Оформить заказ", actualResult);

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
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorSaucesButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
		String actualResult = driver.findElement(mainPageConstructor.locatorSaucesButton).getText();
		assertEquals("Соусы", actualResult);
	}

	@Test
	@Description("Раздел «Конструктор», проверка перехода к разделу «Начинки»")
	public void checkTransitionToToppingsPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickToppingsButton();

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorToppingsButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
		String actualResult = driver.findElement(mainPageConstructor.locatorToppingsButton).getText();
		assertEquals("Начинки", actualResult);
	}

	@Test
	@Description("Раздел «Конструктор», проверка перехода к разделу «Булки»")
	public void checkTransitionToBunsPositive() throws InterruptedException {
		MainPageConstructor mainPageConstructor = new MainPageConstructor(driver);
		mainPageConstructor.clickToppingsButton();
		mainPageConstructor.clickBunsButton();

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(mainPageConstructor.locatorBunsButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
		String actualResult = driver.findElement(mainPageConstructor.locatorBunsButton).getText();
		assertEquals("Булки", actualResult);
	}
}
