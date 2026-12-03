
package study.inno.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class AdminLoginPage {

    // Открытие страницы авторизации
    @Step("Открыть страницу авторизации")
    public AdminLoginPage openPage() {
        open(study.inno.config.TestConfig.getBaseUrl() + "login");
        return this;
    }

    // Ввод логина
    @Step("Ввести логин")
    public AdminLoginPage enterUsername(String username) {
        $("#username").setValue(username);
        return this;
    }

    // Ввод пароля
    @Step("Ввести пароль")
    public AdminLoginPage enterPassword(String password) {
        $("#password").setValue(password);
        return this;
    }

    // Нажатие кнопки входа
    @Step("Нажать кнопку входа")
    public AdminLoginPage clickLogin() {
        $("button.primary").click();
        return this;
    }

    // Полная авторизация
    @Step("Авторизоваться под пользователем {username}")
    public AdminLoginPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    // Авторизация с конфигурационными данными
    @Step("Авторизоваться с учётными данными администратора")
    public AdminLoginPage loginAsAdmin() {
        return login(
                study.inno.config.TestConfig.getAdminUsername(),
                study.inno.config.TestConfig.getAdminPassword()
        );
    }

    // Базовые проверки элементов формы
    @Step("Проверить видимость элементов формы авторизации")
    public AdminLoginPage shouldBeVisible() {
        $("#username").shouldBe(visible);
        $("#password").shouldBe(visible);
        $("button.primary").shouldBe(visible);
        return this;
    }

    // Получение поля логина
    @Step("Получить поле логина")
    public SelenideElement getUsernameField() {
        return $("#username");
    }

    // Получение поля пароля
    @Step("Получить поле пароля")
    public SelenideElement getPasswordField() {
        return $("#password");
    }

    // Получение кнопки входа
    @Step("Получить кнопку входа")
    public SelenideElement getLoginButton() {
        return $("button.primary");
    }

    // Проверка успешной авторизации
    @Step("Проверить успешную авторизацию администратора")
    public AdminLoginPage shouldBeLoggedIn() {
        $("#n-name").shouldBe(visible);
        return this;
    }
}
