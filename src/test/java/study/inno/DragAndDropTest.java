package study.inno;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.interactions.Actions;

import java.math.BigDecimal;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

import study.inno.config.TestConfig;

public class DragAndDropTest extends BaseTest {

    // Задача 1.1. Перетащить товар в корзину с помощью Drag-and-Drop
    @Test
    void dragProductToCart() {

        // Получаем название и цену товара из JSON
        String productName = TestConfig.getProductName();
        double productPrice = TestConfig.getProductPrice();

        // Находим карточку товара по названию из конфигурации
        SelenideElement product = findProductCard(productName, productPrice);

        // Находим кнопку корзины
        SelenideElement cartButton = findCartButton();

        // Перетаскиваем товар в корзину
        dragProduct(product, cartButton);

        // Проверяем, что счётчик корзины показывает 1
        checkCartCount("1");

        // Открываем корзину
        openCart(cartButton);

        // Проверяем, что товар отображается в корзине
        checkProductInCart(productName);
    }

    @Step("Найти карточку товара: {productName}")
    private SelenideElement findProductCard(
            String productName,
            double productPrice
    ) {
        return $$("#products-list .product-card")
                .findBy(attribute("data-name", productName))
                .shouldHave(attribute(
                        "data-price",
                        BigDecimal.valueOf(productPrice)
                                .stripTrailingZeros()
                                .toPlainString()
                ));
    }

    @Step("Найти кнопку открытия корзины")
    private SelenideElement findCartButton() {
        return $("#open-cart-btn");
    }

    @Step("Перетащить товар в корзину")
    private void dragProduct(
            SelenideElement product,
            SelenideElement cartButton
    ) {
        new Actions(WebDriverRunner.getWebDriver())
                .clickAndHold(product)
                .moveToElement(cartButton)
                .release()
                .perform();
    }

    @Step("Проверить количество товаров в корзине: {expectedCount}")
    private void checkCartCount(String expectedCount) {
        $("#cart-count").shouldHave(text(expectedCount));
    }

    @Step("Открыть корзину")
    private void openCart(SelenideElement cartButton) {
        cartButton.click();
    }

    @Step("Проверить наличие товара в корзине: {productName}")
    private void checkProductInCart(String productName) {
        $("#cart-items").shouldHave(text(productName));
    }
}