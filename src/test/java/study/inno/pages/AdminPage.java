
package study.inno.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class AdminPage {

    // Открытие панели администратора
    public AdminPage openPage() {
        open(study.inno.config.TestConfig.getBaseUrl() + "admin");
        $("#n-name").shouldBe(visible);
        return this;
    }

    // Получение поля нового названия товара
    public SelenideElement getNewProductNameField() {
        return $("#n-name");
    }

    // Получение поля новой цены товара
    public SelenideElement getNewProductPriceField() {
        return $("#n-price");
    }

    // Получение кнопки создания товара
    public SelenideElement getAddProductButton() {
        return $("#add-btn");
    }

    // Проверка видимости формы добавления товара
    public AdminPage shouldBeVisible() {
        getNewProductNameField().shouldBe(visible);
        getNewProductPriceField().shouldBe(visible);
        getAddProductButton().shouldBe(visible);
        return this;
    }

    // Добавление нового товара
    public AdminPage addProduct(String name, double price) {
        getNewProductNameField().setValue(name);
        getNewProductPriceField().setValue(String.valueOf(price));
        getAddProductButton().click();
        return this;
    }

    // Получение строки товара по ID
    public SelenideElement getProductRowElement(String id) {
        return $$("#tbody tr")
                .findBy(text(id));
    }

    // Получение поля названия существующего товара
    public SelenideElement getProductNameField(String id) {
        return $("#nm-" + id);
    }

    // Получение поля цены существующего товара
    public SelenideElement getProductPriceField(String id) {
        return $("#pr-" + id);
    }

    // Получение кнопки сохранения изменений
    public SelenideElement getSaveProductButton(String id) {
        return $("button[data-action='update'][data-id='" + id + "']");
    }

    // Изменение названия товара
    public AdminPage changeProductName(String id, String newName) {
        getProductNameField(id).setValue(newName);
        return this;
    }

    // Изменение цены товара
    public AdminPage changeProductPrice(String id, double newPrice) {
        getProductPriceField(id).setValue(String.valueOf(newPrice));
        return this;
    }

    // Сохранение изменений товара
    public AdminPage saveProduct(String id) {
        getSaveProductButton(id).click();
        return this;
    }

    // Редактирование товара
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
    public String getLastToastText() {
        return $$("#toast-container > *")
                .last()
                .getText();
    }
}
