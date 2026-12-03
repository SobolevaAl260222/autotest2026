
package study.inno.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class AdminPage {

    // Открытие панели администратора
    @Step("Открыть панель администратора")
    public AdminPage openPage() {
        open(study.inno.config.TestConfig.getBaseUrl() + "admin");
        $("#n-name").shouldBe(visible);
        return this;
    }

    // Получение поля нового названия товара
    @Step("Получить поле нового названия товара")
    public SelenideElement getNewProductNameField() {
        return $("#n-name");
    }

    // Получение поля новой цены товара
    @Step("Получить поле новой цены товара")
    public SelenideElement getNewProductPriceField() {
        return $("#n-price");
    }

    // Получение кнопки создания товара
    @Step("Получить кнопку создания товара")
    public SelenideElement getAddProductButton() {
        return $("#add-btn");
    }

    // Проверка видимости формы добавления товара
    @Step("Проверить видимость формы добавления товара")
    public AdminPage shouldBeVisible() {
        getNewProductNameField().shouldBe(visible);
        getNewProductPriceField().shouldBe(visible);
        getAddProductButton().shouldBe(visible);
        return this;
    }

    // Добавление нового товара
    @Step("Добавить новый товар: {name}, цена: {price}")
    public AdminPage addProduct(String name, double price) {
        getNewProductNameField().setValue(name);
        getNewProductPriceField().setValue(String.valueOf(price));
        getAddProductButton().click();
        return this;
    }

    // Получение строки товара по ID
    @Step("Найти строку товара с ID: {id}")
    public SelenideElement getProductRowElement(String id) {
        return $$("#tbody tr")
                .findBy(text(id));
    }

    // Получение поля названия существующего товара
    @Step("Получить поле названия товара с ID: {id}")
    public SelenideElement getProductNameField(String id) {
        return $("#nm-" + id);
    }

    // Получение поля цены существующего товара
    @Step("Получить поле цены товара с ID: {id}")
    public SelenideElement getProductPriceField(String id) {
        return $("#pr-" + id);
    }

    // Получение кнопки сохранения изменений
    @Step("Получить кнопку сохранения товара с ID: {id}")
    public SelenideElement getSaveProductButton(String id) {
        return $("button[data-action='update'][data-id='" + id + "']");
    }

    // Изменение названия товара
    @Step("Изменить название товара с ID {id} на {newName}")
    public AdminPage changeProductName(String id, String newName) {
        getProductNameField(id).setValue(newName);
        return this;
    }

    // Изменение цены товара
    @Step("Изменить цену товара с ID {id} на {newPrice}")
    public AdminPage changeProductPrice(String id, double newPrice) {
        getProductPriceField(id).setValue(String.valueOf(newPrice));
        return this;
    }

    // Сохранение изменений товара
    @Step("Сохранить изменения товара с ID: {id}")
    public AdminPage saveProduct(String id) {
        getSaveProductButton(id).click();
        return this;
    }

    // Редактирование товара
    @Step("Отредактировать товар с ID: {id}")
    public AdminPage editProduct(
            String id,
            String newName,
            double newPrice
    ) {
        changeProductName(id, newName);
        changeProductPrice(id, newPrice);
        saveProduct(id);
        return this;
    }

    // Получение последнего уведомления
    @Step("Получить текст последнего уведомления")
    public String getLastToastText() {
        return $$("#toast-container > *")
                .last()
                .getText();
    }
}
