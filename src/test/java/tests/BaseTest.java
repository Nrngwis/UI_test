package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("SauceDemo Tests")
public class BaseTest {
    public enum LoginResult {
        SUCCESSED("Products", null),
        LOCKED_OUT("Epic sadface: Sorry, this user has been locked out.", "error"),
        WRONG_CREDENTIALS("Epic sadface: Username and password do not match", "error"),
        PROBLEM_USER("Products", null);

        final String expectedMessage;
        final String elementType;

        LoginResult(String expectedMessage, String elementType) {
            this.expectedMessage = expectedMessage;
            this.elementType = elementType;
        }
    }

    @BeforeAll
    public static void setupAllure() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }


    @BeforeEach
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.pageLoadTimeout = 30_000;
        Configuration.screenshots = true;
        Selenide.open("http://www.saucedemo.com");
    }


    @Attachment(value = "Скриншот", type = "image/png")
    public byte[] takeScreenshot() {
        try {
            return ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            return new byte[0];
        }
    }

    @Attachment(value = "Текст ошибки", type = "text/plain")
    public String attachError(String text) {
        return text;
    }

    @Step



    @AfterAll
    public static void end() {
        Selenide.closeWebDriver();
    }



}
