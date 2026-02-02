package pojo;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.File;

public class Browser {

	public WebDriver getWebDriver(String browserName)  throws InterruptedException {

		switch (browserName.toLowerCase()) {
			case "chrome":
				System.setProperty("webdriver.chrome.driver", "src\\main\\resources\\chrome\\chromedriver.exe");
				return new ChromeDriver();

				case "yandex":
				System.setProperty("webdriver.chrome.driver","src\\main\\resources\\yandex\\chromedriver.exe");
				ChromeOptions options = new ChromeOptions();
				//таймауты и стабильность
				options.addArguments("--no-sandbox");
				options.addArguments("--disable-dev-shm-usage");
				options.addArguments("--disable-gpu");
				options.addArguments("--remote-debugging-port=9222");

				String yandexPath = System.getenv("YANDEX_BROWSER_PATH");
				if (yandexPath == null || yandexPath.isEmpty()) {
					throw new IllegalStateException(
							"Переменная окружения YANDEX_BROWSER_PATH не установлена. " +
									"Установите её в путь к Яндекс.Браузеру (например: " +
									"C:\\Users\\User\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe)"
					);
				}

				options.setBinary(yandexPath);
				return new ChromeDriver(options);
			default:
				throw new IllegalArgumentException("Не поддерживаемый браузер: " + browserName);
		}
	}
}
