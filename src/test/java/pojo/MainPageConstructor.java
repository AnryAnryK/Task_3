package pojo;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainPageConstructor {

	WebDriver driver;
	WebElement element;

	// Главная страница Заказа
	// Локатор кнопки "Конструктор" Главной страницы
	private final By locatorConstructorButton = By.xpath("(.//*[@class='AppHeader_header__linkText__3q_va ml-2'])[1]");

	// Локатор кнопки "Лента Заказов" Главной страницы
	private final By locatorLentaOrdersButton = By.xpath("(.//*[@class='AppHeader_header__linkText__3q_va ml-2'])[2]");

	// Локатор кнопки "Личный Кабинет" Главной страницы
	private final By locatorPersonalAccountButton = By.xpath("(.//*[@class='AppHeader_header__linkText__3q_va ml-2'])[3]");

	// Локатор кнопки "Булки" Главной страницы
	public final By locatorBunsButton = By.xpath("(.//*[@class='text text_type_main-default'])[1]");

	// Локатор кнопки "Соусы" Главной страницы
	public final By locatorSaucesButton = By.xpath("(.//*[@class='text text_type_main-default'])[2]");

	// Локатор кнопки "Начинки" Главной страницы
	public final By locatorToppingsButton = By.xpath("(.//*[@class='text text_type_main-default'])[3]");

	// Локатор кнопки "Войти в аккаунт" Главной страницы
	public final By locatorLoginToAccountButton = By.xpath(".//*[text()='Войти в аккаунт']");

	// Локатор кнопки "Оформить заказ" (появляется после успешного "Войти в аккаунт") Главной страницы
	public final By locatorPlaceAnOrderButton = By.xpath(".//*[text()='Оформить заказ']");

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
	public void clickSaucesButton() {
		driver.findElement(locatorSaucesButton).click();
	}

	@Step("кликнуть по кнопке Начинки")
	public void clickToppingsButton() {
		driver.findElement(locatorToppingsButton).click();
	}

	@Step("кликнуть по кнопке Булки")
	public void clickBunsButton() {
		driver.findElement(locatorBunsButton).click();
	}
}
