
package study.inno.assertions;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import study.inno.pages.MainPage;
import study.inno.pages.AdminPage;
import study.inno.pages.AdminLoginPage;

import static com.codeborne.selenide.Condition.visible;
import static org.assertj.core.api.Assertions.assertThat;

public class PageAssert {

    // Проверка видимости элемента
    @Step("Проверить видимость элемента")
    public void assertElementVisible(SelenideElement element) {
        element.shouldBe(visible);
    }

    // Проверка равенства текста
    @Step("Проверить соответствие текста: ожидается {expected}")
    public void assertTextEquals(String actual, String expected) {
        assertThat(actual)
                .as("Текст должен соответствовать ожидаемому")
                .isEqualTo(expected);
    }

    // Проверка наличия текста
    @Step("Проверить наличие текста: {expected}")
    public void assertTextContains(String actual, String expected) {
        assertThat(actual)
                .as("Текст должен содержать ожидаемое значение")
                .contains(expected);
    }

    // Проверка значения поля
    @Step("Проверить значение поля: {expectedValue}")
    public void assertInputValue(
            SelenideElement element,
            String expectedValue
    ) {
        element.shouldBe(visible);

        assertThat(element.getValue())
                .as("Значение поля должно соответствовать ожидаемому")
                .isEqualTo(expectedValue);
    }

    // Проверка наличия товара на витрине
    @Step("Проверить видимость товара на витрине: {productName}")
    public void assertProductVisible(
            MainPage mainPage,
            String productName
    ) {
        assertElementVisible(mainPage.getProductCard(productName));
    }

    // Проверка содержимого корзины
    @Step("Проверить наличие товара в корзине: {productName}")
    public void assertCartContains(
            MainPage mainPage,
            String productName
    ) {
        assertTextContains(mainPage.getCartItemsText(), productName);
    }

    // Проверка количества товаров в корзине
    @Step("Проверить количество товаров в корзине: {expectedCount}")
    public void assertCartCount(
            MainPage mainPage,
            String expectedCount
    ) {
        assertTextEquals(mainPage.getCartCount(), expectedCount);
    }

    // Проверка общей стоимости корзины
    @Step("Проверить общую стоимость корзины: {expectedTotal}")
    public void assertCartTotal(
            MainPage mainPage,
            double expectedTotal
    ) {
        assertThat(mainPage.getCartTotal())
                .as("Общая стоимость корзины")
                .isEqualTo(expectedTotal);
    }

    // Проверка, что стоимость не превышает лимит
    @Step("Проверить, что стоимость корзины не превышает {maxTotal}")
    public void assertCartTotalNotExceed(
            MainPage mainPage,
            double maxTotal
    ) {
        assertThat(mainPage.getCartTotal())
                .as("Стоимость заказа не должна превышать " + maxTotal)
                .isLessThanOrEqualTo(maxTotal);
    }

    // Проверка уведомления
    @Step("Проверить содержание уведомления: {expectedText}")
    public void assertNotificationContains(
            String notification,
            String expectedText
    ) {
        assertTextContains(notification, expectedText);
    }

    // Проверка видимости товара в админке
    @Step("Проверить наличие товара в панели администратора: ID {productId}")
    public void assertAdminProductVisible(
            AdminPage adminPage,
            String productId
    ) {
        assertElementVisible(adminPage.getProductRowElement(productId));
    }

    // Проверка названия товара в админке
    @Step("Проверить название товара с ID {productId}: {expectedName}")
    public void assertProductName(
            AdminPage adminPage,
            String productId,
            String expectedName
    ) {
        assertInputValue(
                adminPage.getProductNameField(productId),
                expectedName
        );
    }

    // Проверка цены товара в админке
    @Step("Проверить цену товара с ID {productId}: {expectedPrice}")
    public void assertProductPrice(
            AdminPage adminPage,
            String productId,
            String expectedPrice
    ) {
        assertInputValue(
                adminPage.getProductPriceField(productId),
                expectedPrice
        );
    }

    // Проверка видимости формы авторизации
    @Step("Проверить видимость формы авторизации")
    public void assertLoginFormVisible(AdminLoginPage loginPage) {
        assertElementVisible(loginPage.getUsernameField());
        assertElementVisible(loginPage.getPasswordField());
        assertElementVisible(loginPage.getLoginButton());
    }
}
