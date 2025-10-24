package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

public class TestBase {
    @BeforeAll
    public static void setUp() {
        Configuration.browserSize = "1920 1080";
        Configuration.baseUrl = "https://moscow.petrovich.ru/";
        Configuration.pageLoadStrategy = "normal";
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
