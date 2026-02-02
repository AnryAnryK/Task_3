import api.CreateUserApiHelper;
import api.CreateUserApiTest;
import api.MetaDataUserApi;
import com.github.javafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pojo.Browser;

public class BaseTest {
	WebDriver driver;
	Browser browser = new Browser();
	public static String testEmail;
	public static String testPassword;

	@BeforeEach
	public void setUp() throws InterruptedException {
		MetaDataUserApi metaDataUserApi = new MetaDataUserApi();
		testEmail = metaDataUserApi.getEmail();
		testPassword = metaDataUserApi.getPassword();

		CreateUserApiHelper createUserApiHelper = new CreateUserApiHelper();
		createUserApiHelper.createNewUniqeUserUiHelper(metaDataUserApi.asMetaDataUserApi());

		String browserName = System.getProperty("browser", "chrome");
		driver = browser.getWebDriver(browserName);

		driver.manage().window().maximize();
		driver.get("https://stellarburgers.education-services.ru/");
	}

	@AfterEach
	public void tearDown() {
		driver.quit();
	}
}
