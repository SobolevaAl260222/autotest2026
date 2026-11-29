
package study.inno;

import org.junit.jupiter.api.Test;

import study.inno.assertions.PageAssert;
import study.inno.pages.MainPage;
import study.inno.pages.AdminLoginPage;
import study.inno.pages.AdminPage;

import java.util.UUID;

public class PageObjectTest extends BaseTest {

    private final MainPage mainPage = new MainPage();
    private final AdminLoginPage loginPage = new AdminLoginPage();
    private final AdminPage adminPage = new AdminPage();
    private final PageAssert pageAssert = new PageAssert();

    // Задача 2.1 — добавить 3 единицы товара,
    // оформить заказ и проверить уведомление
    @Test
    void makeOrderWithThreeProducts() {

        mainPage.openPage();

        String productName = "банан";

        // Получаем цену товара
        double productPrice = mainPage.getProductPrice(productName);

        // Добавляем 3 единицы товара
        mainPage.addProductWithQuantity(productName, 3);

        // Открываем корзину
        mainPage.openCart();

        // Проверяем количество и содержимое корзины
        pageAssert.assertCartCount(mainPage, "3");
        pageAssert.assertCartContains(mainPage, productName);

        // Проверяем общую стоимость
        double expectedTotal = productPrice * 3;

        pageAssert.assertCartTotal(mainPage, expectedTotal);
        pageAssert.assertCartTotalNotExceed(mainPage, 300);

        // Оформляем заказ
        mainPage.makeOrder();

// Получаем уведомление
        String notification = mainPage.getOrderAlertText();

// Проверяем уведомление
        pageAssert.assertNotificationContains(
                notification,
                "Заказ принят в обработку!"
        );
    }

    // Задача 2.2 — добавить несколько разных товаров
    // и проверить общую стоимость корзины
    @Test
    void addDifferentProductsAndCheckTotal() {

        mainPage.openPage();

        String firstProduct = "банан";
        String secondProduct = "груша";

        // Получаем цены товаров
        double firstPrice = mainPage.getProductPrice(firstProduct);
        double secondPrice = mainPage.getProductPrice(secondProduct);

        // Добавляем товары в корзину
        mainPage.addProductToCart(firstProduct);
        mainPage.addProductToCart(secondProduct);

        // Открываем корзину
        mainPage.openCart();

        // Проверяем наличие обоих товаров
        pageAssert.assertCartContains(mainPage, firstProduct);
        pageAssert.assertCartContains(mainPage, secondProduct);

        // Проверяем правильность общей стоимости
        double expectedTotal = firstPrice + secondPrice;

        pageAssert.assertCartTotal(mainPage, expectedTotal);
    }

    // Задача 2.3 — войти в админку и добавить товар
    @Test
    void addProductThroughAdmin() {

        String productName = "Test-" +
                UUID.randomUUID().toString().substring(0, 8);

        double productPrice = 125;

        // Открываем страницу авторизации
        loginPage.openPage();

        // Проверяем элементы формы
        loginPage.shouldBeVisible();

        // Авторизуемся под администратором
        loginPage.loginAsAdmin();

        // Открываем панель администратора
        adminPage.openPage();

        // Проверяем форму добавления товара
        adminPage.shouldBeVisible();

        // Добавляем новый товар
        adminPage.addProduct(productName, productPrice);

        // Проверяем уведомление после добавления
        String notification = adminPage.getLastToastText();

        pageAssert.assertNotificationContains(
                notification,
                "Товар успешно добавлен!"
        );
    }

    // Задача 2.4 — войти в админку и отредактировать товар
    @Test
    void editProductThroughAdmin() {

        // ID товара "Банан" из текущей таблицы админки
        String productId = "2";

        String newName = "Updated-" +
                UUID.randomUUID().toString().substring(0, 8);

        String newPrice = "200.0";

        // Открываем страницу авторизации
        loginPage.openPage();

        // Проверяем форму авторизации
        loginPage.shouldBeVisible();

        // Авторизуемся
        loginPage.loginAsAdmin();

        // Открываем панель администратора
        adminPage.openPage();

        // Проверяем, что товар существует
        pageAssert.assertAdminProductVisible(
                adminPage,
                productId
        );

        // Изменяем название и цену товара
        adminPage.editProduct(
                productId,
                newName,
                Double.parseDouble(newPrice)
        );

        // Проверяем, что изменения сохранились
        pageAssert.assertProductName(
                adminPage,
                productId,
                newName
        );

        pageAssert.assertProductPrice(
                adminPage,
                productId,
                newPrice
        );
    }
}
