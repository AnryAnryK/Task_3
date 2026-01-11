package pojo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.File;

public class Browser {

	public WebDriver getWebDriver(String browserName)  throws InterruptedException {

		switch (browserName.toLowerCase()) {
			case "chrome":
				System.setProperty("webdriver.chrome.driver", "src\\main\\resources\\chromedriver.exe");
				return new ChromeDriver();
			case "yandex":
				System.setProperty("webdriver.chrome.driver","src\\main\\resources\\chromedriver.exe");
				ChromeOptions options = new ChromeOptions();
				//таймауты и стабильность
				options.addArguments("--no-sandbox");
				options.addArguments("--disable-dev-shm-usage");
				options.addArguments("--disable-gpu");
				options.addArguments("--remote-debugging-port=9222");

				options.setBinary("C:\\Users\\User\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
				return new ChromeDriver(options);
			default:
				throw new IllegalArgumentException("Не поддерживаемый браузер: " + browserName);
		}
	}
}
