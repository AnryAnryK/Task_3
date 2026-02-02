package api;

import io.qameta.allure.Step;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserApiHelper {

	@Step("создание уникального юзера")
	public String createNewUniqeUserUiHelper(MetaDataUserApi metaDataUserApi) {
		return
				given()
						.header("Content-type", "application/json")
						.log().all()
						.body(metaDataUserApi)
						.when()
						.post("https://stellarburgers.education-services.ru/api/auth/register")
						.then()
						.statusCode(200)
						.log().all()
						.assertThat().body("user.email", equalTo(metaDataUserApi.email))
						.assertThat().body("user.name", equalTo(metaDataUserApi.name))
						.extract()
						.path("accessToken");
	}

	@Step("Попытка Создать нового уникального Пользователя с Неверным Паролем")
	public String createNewUniqeUserUiWithIncorrectPasswordHelper(MetaDataUserApi metaDataUserApi) {
		return
				given()
						.header("Content-type", "application/json")
						.log().all()
						.body(metaDataUserApi)
						.when()
						.post("https://stellarburgers.education-services.ru/api/auth/register")
						.then()
						.statusCode(403)  // ранее, с декабря 2025 по 2026.02.02 здесь был баг (подробно см. комментарий к строке ниже), так что тут я ставлю 403 код, но строку ниже сознательно НЕ убираю !
//						.statusCode(200)  // ставлю код 200, но это у вас баг - должен быть 403, если чётко следовать заданию !! В задании нужно было провести тест на Регистрация с Ошибкой для некорректного пароля (якобы Минимальный пароль — шесть символов   - так вот Нет у вас на ресурсе такого ограничения ! проходит пароль даже с одним (!) знаком) - например в defaulUserUi1WithIncorrectPassword()  я использовал пароль из одного (!) символа и получил успешный 200 код: "email": "incorrectuiemail1131@mail.com",   "password": "u",  "name": "incorrectuiemail1131"
						.extract()
						.path("accessToken");
	}
}
