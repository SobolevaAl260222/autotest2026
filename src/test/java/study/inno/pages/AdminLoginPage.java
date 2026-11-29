
package study.inno.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class AdminLoginPage {

    // Открытие страницы авторизации
    public AdminLoginPage openPage() {
        open(study.inno.config.TestConfig.getBaseUrl() + "login");
        return this;
    }

    // Ввод логина
    public AdminLoginPage enterUsername(String username) {
        $("#username").setValue(username);
        return this;
    }

    // Ввод пароля
    public AdminLoginPage enterPassword(String password) {
        $("#password").setValue(password);
        return this;
    }

    // Нажатие кнопки входа
    public AdminLoginPage clickLogin() {
        $("button.primary").click();
        return this;
    }

    // Полная авторизация
    public AdminLoginPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    // Авторизация с конфигурационными данными
    public AdminLoginPage loginAsAdmin() {
        return login(
                study.inno.config.TestConfig.getAdminUsername(),
                study.inno.config.TestConfig.getAdminPassword()
        );
    }

    // Базовые проверки элементов формы
    public AdminLoginPage shouldBeVisible() {
        $("#username").shouldBe(visible);
        $("#password").shouldBe(visible);
        $("button.primary").shouldBe(visible);
        return this;
    }

    public SelenideElement getUsernameField() {
        return $("#username");
    }

    public SelenideElement getPasswordField() {
        return $("#password");
    }

    public SelenideElement getLoginButton() {
        return $("button.primary");
    }

    // Проверка успешной авторизации
    public AdminLoginPage shouldBeLoggedIn() {
        $("#n-name").shouldBe(visible);
        return this;
    }
}
