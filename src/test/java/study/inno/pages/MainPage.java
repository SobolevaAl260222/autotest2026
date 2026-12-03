
package study.inno.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    // Открытие главной страницы
    @Step("Открыть главную страницу")
    public MainPage openPage() {
        open(study.inno.config.TestConfig.getBaseUrl());
        return this;
    }

    // Получение карточки товара по названию
    @Step("Найти карточку товара: {productName}")
    public SelenideElement getProductCard(String productName) {
        return $$(".product-card")
                .findBy(attribute("data-name", productName));
    }

    // Получение ID товара из карточки
    @Step("Получить ID товара: {productName}")
    public String getProductId(String productName) {
        return getProductCard(productName).getAttribute("data-id");
    }

    // Получение цены товара
    @Step("Получить цену товара: {productName}")
    public double getProductPrice(String productName) {
        return Double.parseDouble(
                getProductCard(productName).getAttribute("data-price")
        );
    }

    // Добавление одной единицы товара в корзину
    @Step("Добавить товар в корзину: {productName}")
    public MainPage addProductToCart(String productName) {
        getProductCard(productName)
                .$("[data-action='add-to-cart']")
                .click();
        return this;
    }

    // Установка количества товара
    @Step("Установить количество товара {productName}: {quantity}")
    public MainPage setProductQuantity(String productName, int quantity) {
        String id = getProductId(productName);
        $("#q-" + id).setValue(String.valueOf(quantity));
        return this;
    }

    // Добавление товара в корзину с заданным количеством
    @Step("Добавить товар {productName} в корзину в количестве {quantity}")
    public MainPage addProductWithQuantity(String productName, int quantity) {
        setProductQuantity(productName, quantity);
        addProductToCart(productName);
        return this;
    }

    // Открытие корзины
    @Step("Открыть корзину")
    public MainPage openCart() {
        $("#open-cart-btn").click();
        return this;
    }

    // Получение общей стоимости корзины
    @Step("Получить общую стоимость корзины")
    public double getCartTotal() {
        String total = $("#total-price").getText()
                .replaceAll("[^0-9,\\.]", "")
                .replace(",", ".");
        return Double.parseDouble(total);
    }

    // Получение счётчика товаров в корзине
    @Step("Получить количество товаров в корзине")
    public String getCartCount() {
        return $("#cart-count").getText();
    }

    // Получение содержимого корзины
    @Step("Получить содержимое корзины")
    public String getCartItemsText() {
        return $("#cart-items").getText();
    }

    // Оформление заказа
    @Step("Оформить заказ")
    public MainPage makeOrder() {
        $("#makeOrder").click();
        return this;
    }

    // Получение последнего уведомления
    @Step("Получить текст последнего уведомления")
    public String getLastToastText() {
        return $$("#toast-container .toast")
                .last()
                .getText();
    }

    // Проверка наличия товара на витрине
    @Step("Проверить наличие товара на витрине: {productName}")
    public MainPage shouldSeeProduct(String productName) {
        getProductCard(productName).shouldBe(visible);
        return this;
    }

    // Получение элемента с товарами в корзине
    @Step("Получить элемент с товарами в корзине")
    public SelenideElement getCartItemsElement() {
        return $("#cart-items");
    }

    // Получение текста уведомления после оформления заказа
    @Step("Получить текст уведомления после оформления заказа")
    public String getOrderAlertText() {
        SelenideElement notification = $$("#toast-container .toast")
                .last();

        notification.shouldBe(visible);

        return notification.getText();
    }
}
