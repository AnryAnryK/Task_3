package pojo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPageOrderFeed {

	WebDriver driver;
	WebElement element;

	// Главная страница Заказа
	// Локатор Списка заказов (локатор 1-го заказа) из раздела "Лента Заказов" Главной страницы
	private final By locatorFirstOrderFromLentaOrdersButton  = By.xpath("(.//*[@class='OrderFeed_list__OLh59'])[1]");

	// Локатор Списка заказов "Готовы" из раздела "Лента Заказов" Главной страницы
	private final By locatorOrdersDone  = By.xpath(".//*[@class='OrderFeed_orderList__cBvyi']");

	// Локатор Списка заказов "В Работе" из раздела "Лента Заказов" Главной страницы
	private final By locatorOrdersInWork  = By.xpath(".//*[@class='OrderFeed_orderListReady__1YFem OrderFeed_orderList__cBvyi']");

	// Локатор Списка заказов "Выполнено за все время" из раздела "Лента Заказов" Главной страницы
	private final By locatorOrdersDoneAtAllTime  = By.xpath("(.//*[@class='OrderFeed_number__2MbrQ text text_type_digits-large'])[1]");

	// Локатор Списка заказов "Выполнено за сегодня" из раздела "Лента Заказов" Главной страницы
	private final By locatorOrdersDoneOnToday  = By.xpath("(.//*[@class='OrderFeed_number__2MbrQ text text_type_digits-large'])[2]");

	// Локатор Списка заказов "Лента заказов" из раздела "Лента Заказов" Главной страницы
	private final By locatorLentaOrders  = By.xpath(".//*[@class='OrderFeed_list__OLh59']");


}
