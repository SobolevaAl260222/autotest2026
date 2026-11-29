
package study.inno.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    // Открытие главной страницы
    public MainPage openPage() {
        open(study.inno.config.TestConfig.getBaseUrl());
        return this;
    }

    // Получение карточки товара по названию
    public SelenideElement getProductCard(String productName) {
        return $$(".product-card")
                .findBy(attribute("data-name", productName));
    }

    // Получение ID товара из карточки
    public String getProductId(String productName) {
        return getProductCard(productName).getAttribute("data-id");
    }

    // Получение цены товара
    public double getProductPrice(String productName) {
        return Double.parseDouble(
                getProductCard(productName).getAttribute("data-price")
        );
    }

    // Добавление одной единицы товара в корзину
    public MainPage addProductToCart(String productName) {
        getProductCard(productName)
                .$("[data-action='add-to-cart']")
                .click();
        return this;
    }

    // Установка количества товара
    public MainPage setProductQuantity(String productName, int quantity) {
        String id = getProductId(productName);
        $("#q-" + id).setValue(String.valueOf(quantity));
        return this;
    }

    // Добавление товара в корзину с заданным количеством
    public MainPage addProductWithQuantity(String productName, int quantity) {
        setProductQuantity(productName, quantity);
        addProductToCart(productName);
        return this;
    }

    // Открытие корзины
    public MainPage openCart() {
        $("#open-cart-btn").click();
        return this;
    }

    // Получение общей стоимости корзины
    public double getCartTotal() {
        String total = $("#total-price").getText()
                .replaceAll("[^0-9,\\.]", "")
                .replace(",", ".");
        return Double.parseDouble(total);
    }

    // Получение счётчика товаров в корзине
    public String getCartCount() {
        return $("#cart-count").getText();
    }

    // Получение содержимого корзины
    public String getCartItemsText() {
        return $("#cart-items").getText();
    }

    // Оформление заказа
    public MainPage makeOrder() {
        $("#makeOrder").click();
        return this;
    }

    // Получение последнего уведомления
    public String getLastToastText() {
        return $$("#toast-container .toast")
                .last()
                .getText();
    }

    // Проверка наличия товара на витрине
    public MainPage shouldSeeProduct(String productName) {
        getProductCard(productName).shouldBe(visible);
        return this;
    }

    // Получение элемента с товарами в корзине
    public SelenideElement getCartItemsElement() {
        return $("#cart-items");
    }

    // Получение текста уведомления после оформления заказа
    public String getOrderAlertText() {
        SelenideElement notification = $$("#toast-container .toast")
                .last();

        notification.shouldBe(visible);

        return notification.getText();
    }

}
