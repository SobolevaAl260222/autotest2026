
package study.inno;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import study.inno.config.AllureSelenideConfig;
import study.inno.config.TestConfig;

import static com.codeborne.selenide.Selenide.open;

public class BaseTest {

    private static final Logger log =
            LoggerFactory.getLogger(BaseTest.class);

    @BeforeAll
    static void printConfig() {
        TestConfig.printConfig();
    }

    @BeforeEach
    void setUp() {

        // Подключаем Allure Selenide Listener
        AllureSelenideConfig.configure();

        // Настраиваем тайм-аут Selenide
        Configuration.timeout = TestConfig.getTimeout();

        // Открываем главную страницу
        open(TestConfig.getBaseUrl());

        log.info("Открыта главная страница");
    }
}
