package pojo;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainPageConstructor {

	WebDriver driver;

	// Главная страница Заказа
	// Локатор кнопки "Конструктор" Главной страницы
	private final By locatorConstructorButton = By.xpath(".//*[@href='/' and contains(.,'Конструктор')]");
//	private final By locatorConstructorButton = By.xpath("(.//*[@class='AppHeader_header__linkText__3q_va ml-2'])[1]");  // мой бывший локатор мне тоже нравится

	// Локатор кнопки "Лента Заказов" Главной страницы
	private final By locatorLentaOrdersButton = By.xpath(".//*[@href='/feed' and contains(.,'Лента Заказов')]");
//	private final By locatorLentaOrdersButton = By.xpath("(.//*[@class='AppHeader_header__linkText__3q_va ml-2'])[2]");  // мой бывший локатор мне тоже нравится

	// Локатор кнопки "Личный Кабинет" Главной страницы
	private final By locatorPersonalAccountButton = By.xpath(".//*[@href='/account' and contains(.,'Личный Кабинет')]");
//	private final By locatorPersonalAccountButton = By.xpath("(.//*[@class='AppHeader_header__linkText__3q_va ml-2'])[3]");  // мой бывший локатор мне тоже нравится

	// Локатор кнопки "Булки" Главной страницы
	private final By locatorBunsButton = By.xpath(".//*[@class='text text_type_main-default' and contains(.,'Булки')]");
//	private final By locatorBunsButton = By.xpath("(.//*[@class='text text_type_main-default'])[1]"); // мой бывший локатор мне тоже нравится

	// Локатор кнопки "Соусы" Главной страницы
	private final By locatorSaucesButton = By.xpath(".//*[@class='text text_type_main-default' and contains(.,'Соусы')]");
//	private final By locatorSaucesButton = By.xpath("(.//*[@class='text text_type_main-default'])[2]"); // мой бывший локатор мне тоже нравится

	// Локатор кнопки "Начинки" Главной страницы
	private final By locatorToppingsButton = By.xpath(".//*[@class='text text_type_main-default' and contains(.,'Начинки')]");
//	private final By locatorToppingsButton = By.xpath("(.//*[@class='text text_type_main-default'])[3]"); // мой бывший локатор мне тоже нравится

	// Локатор перехода по кнопкам/разделам "Булки", "Соусы", "" Главной страницы
	private final By locatorBunsSaucesToppingsButtons = By.xpath(".//*[@style='display: flex;']");
//	private final By locatorBunsSaucesToppingsButtons = By.xpath(".//*[contains(@class, 'tab_tab_type_current__2BEPc')]"); // мой бывший локатор мне тоже нравится

	// Локатор кнопки "Войти в аккаунт" Главной страницы
	private final By locatorLoginToAccountButton = By.xpath(".//*[text()='Войти в аккаунт']");

	// Локатор кнопки "Оформить заказ" (появляется после успешного "Войти в аккаунт") Главной страницы
	private final By locatorPlaceAnOrderButton = By.xpath(".//*[text()='Оформить заказ']");

	// Локатор кнопки "Соберите бургер" Главной страницы
	private final By locatorBuildBurgerButton = By.xpath(".//*[text()='Соберите бургер']");

	// Локатор кнопки логотипа "Stellar Burgers" Главной страницы
	private final By locatorLogotypeButton = By.xpath(".//*[@class='AppHeader_header__logo__2D0X2']");


	public MainPageConstructor(WebDriver driver) {
		this.driver = driver;
	}


	@Step("кликнуть по кнопке Личный кабинет")
	public void PersonalCabinet() {
		driver.findElement(locatorPersonalAccountButton).click();
	}

	@Step("кликнуть по кнопке Конструктор")
	public void clickConstructorButton() {
		driver.findElement(locatorConstructorButton).click();
	}

	@Step("кликнуть по кнопке Собрать бургер")
	public By buildBurgerButton() {
		return locatorBuildBurgerButton;
	}

	@Step("кликнуть по кнопке Логотипа")
	public By clickLogotypeButton() {
		return locatorLogotypeButton;
	}

	@Step("кликнуть по кнопке Войти в аккаунт")
	public void clickButtonEnterToAccount() {
		driver.findElement(locatorLoginToAccountButton).click();
	}

	@Step("кликнуть по кнопке Соусы")
	public By clickSaucesButton() {
		return locatorSaucesButton;
	}

	@Step("кликнуть по кнопке Начинки")
	public By clickToppingsButton() {
		return locatorToppingsButton;
	}

	@Step("кликнуть по кнопке Булки")
	public By clickBunsButton() {
		return locatorBunsButton;
	}

	@Step("проверить, что после клика по кнопкам Соусы / Начинки / Булки произошёл переход в соответствующий раздел (локатор для всех них одинаковый при активации соответствующего раздела) ")
	public By checkLocatorBunsSaucesToppingsButtons() {
		return locatorBunsSaucesToppingsButtons;
	}

	@Step("кликнуть по кнопке Оформить заказ")
	public By clickPlaceOrderButton() {
		return locatorPlaceAnOrderButton;
	}

	@Step("проверка появления кнопки Оформить заказ")
	public void checkVisibilityPlaceOrderButton() {
		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(clickPlaceOrderButton()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);

		String actualResult = driver.findElement(clickPlaceOrderButton()).getText();
		assertEquals("Оформить заказ", actualResult);
	}
}
