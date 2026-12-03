package study.inno.config;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;

public final class AllureSelenideConfig {

    private static boolean configured = false;

    private AllureSelenideConfig() {
    }

    public static synchronized void configure() {
        if (configured) {
            return;
        }

        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
                        .includeSelenideSteps(true)
        );

        configured = true;
    }
}