package study.inno.config;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;

public final class AllureRestAssuredConfig {

    private static boolean configured = false;

    private AllureRestAssuredConfig() {
    }

    public static synchronized void configure() {
        if (configured) {
            return;
        }

        RestAssured.filters(new AllureRestAssured());

        configured = true;
    }
}