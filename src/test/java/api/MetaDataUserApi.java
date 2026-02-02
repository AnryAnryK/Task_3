package api;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class MetaDataUserApi {

	String email;
	String password;
	String name;
	String accessToken;

	static Faker faker = new Faker();


	@AfterEach
	public void cleanUpUser() {
		if (accessToken != null) {
			{
				given()
						.header("Content-type", "application/json")
						.header("Authorization", accessToken)
						.log().all()
						.when()
						.delete("https://stellarburgers.education-services.ru/api/auth/user")
						.then()
						.statusCode(202)
						.log().all()
						.assertThat().body("success", equalTo(true));
			}
		}
	}

	public static MetaDataUserApi defaulUserUi1WithIncorrectPassword() {
		return new MetaDataUserApi("incorrectuiemail1138@mail.com", "u", "incorrectuiemail1138");
	}

	public MetaDataUserApi(String email, String password, String name) {
		this.email = email;
		this.password = password;
		this.name = name;
	}

	public MetaDataUserApi() {
		this.email = faker.internet().emailAddress();
		this.password = faker.internet().password();
		this.name = faker.name().fullName();
	}

	public MetaDataUserApi asMetaDataUserApi() {
		return new MetaDataUserApi(email, password, name);
	};

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}


//	@Step("создание уникального юзера")
//	public String createNewUniqeUserUiPositiveTest(MetaDataUserApi metaDataUserApi) {
//		return
//				given()
//						.header("Content-type", "application/json")
//						.log().all()
//						.body(metaDataUserApi)
//						.when()
//						.post("https://stellarburgers.education-services.ru/api/auth/register")
//						.then()
//						.statusCode(200)
//						.log().all()
//						.assertThat().body("user.email", equalTo(metaDataUserApi.email))
//						.assertThat().body("user.name", equalTo(metaDataUserApi.name))
//						.extract()
//						.path("accessToken");
//	}
//
//	@Step("Попытка Создать нового уникального Пользователя с Неверным Паролем")
//	public String createNewUniqeUserUiWithIncorrectPasswordTest(MetaDataUserApi metaDataUserApi) {
//		return
//				given()
//						.header("Content-type", "application/json")
//						.log().all()
//						.body(metaDataUserApi)
//						.when()
//						.post("https://stellarburgers.education-services.ru/api/auth/register")
//						.then()
//						.statusCode(200)  // ставлю код 200, но это у вас баг - должен быть 403, если чётко следовать заданию !! В задании нужно было провести тест на Регистрация с Ошибкой для некорректного пароля (якобы Минимальный пароль — шесть символов   - так вот Нет у вас на ресурсе такого ограничения ! проходит пароль даже с одним (!) знаком) - например в defaulUserUi1WithIncorrectPassword()  я использовал пароль из одного (!) символа и получил успешный 200 код: "email": "incorrectuiemail1131@mail.com",   "password": "u",  "name": "incorrectuiemail1131"
//						.extract()
//						.path("accessToken");
//	}
}
