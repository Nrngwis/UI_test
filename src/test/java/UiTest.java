import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import com.codeborne.video.recorder.junit5.VideoRecorderExtension;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(VideoRecorderExtension.class)
@Epic("SauceDemo Tests")
public class UiTest {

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
        File screenshot = Selenide.screenshot();
        try {
            return screenshot != null ? Files.readAllBytes(screenshot.toPath()) : new byte[0];
        } catch (IOException e) {
            return new byte[0];
        }
    }

    @Attachment(value = "Текст ошибки", type = "text/plain")
    public String attachError(String text) {
        return text;
    }

    public static void logIn() {
        $("#user-name").setValue("standard_user");
        $("#password").setValue("secret_sauce");
        $("#login-button").click();
    }

    public static void addAndGoToCart() {
        logIn();
        $("#add-to-cart-sauce-labs-backpack").click();
        $("#shopping_cart_container > a").click();
    }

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

    @ParameterizedTest
    @CsvSource({
            "standard_user, secret_sauce, SUCCESSED, ",
            "locked_out_user, secret_sauce, LOCKED_OUT",
            "problem_user, secret_sauce, SUCCESSED",
            "performance_glitch_user, secret_sauce, SUCCESSED",
            "error_user, secret_sauce, SUCCESSED",
            "visual_user, secret_sauce, SUCCESSED",
            "fake_user, secret_sauce, WRONG_CREDENTIALS",
            "fake_user2, secret_sauce, WRONG_CREDENTIALS",
            "fake_user3, secret_sauce, WRONG_CREDENTIALS"
    })
    @Feature("Авторизация")
    @Story("Проверка разных пользователей")
    @Severity(SeverityLevel.CRITICAL)
    public void validInvalidUsersTest(String username, String password, LoginResult condition) {
        Allure.parameter("Username", username);
        Allure.parameter("Password", password);

        Selenide.open("http://www.saucedemo.com");

        if (condition == LoginResult.SUCCESSED) {
            $("#user-name").setValue(username);
            $("#password").setValue(password);
            $("#login-button").click();
            $("[data-test='error']").shouldNotBe(visible);
            System.out.println("Logged in!");
        } else if (condition == LoginResult.WRONG_CREDENTIALS) {
            $("#user-name").setValue(username);
            $("#password").setValue(password);
            $("#login-button").click();
            $("[data-test='error']").shouldBe(visible);
            String wrongCredText = $("[data-test='error']").getText();
            attachError(wrongCredText);
            System.out.println(wrongCredText);
        } else if (condition == LoginResult.LOCKED_OUT) {
            $("#user-name").setValue(username);
            $("#password").setValue(password);
            $("#login-button").click();
            String lockedOutText = $("[data-test='error']").getText();
            attachError(lockedOutText);
            System.out.println(lockedOutText);
        }

        takeScreenshot();
    }

    @Test
    @Feature("Товары")
    @Story("Просмотр товара")
    @Severity(SeverityLevel.NORMAL)
    public void oneProductView() {
        logIn();
        $("[data-test='inventory-item-sauce-labs-backpack-img']").click();
        $("#inventory_item_container > div > div > div.inventory_details_img_container").shouldBe(visible);
        takeScreenshot();
    }

    @Test
    @Feature("Корзина")
    @Story("Добавление товара")
    @Severity(SeverityLevel.CRITICAL)
    public void productAddToCart() {
        addAndGoToCart();
        String cartQuantity = $("#cart_contents_container > div > div.cart_list > div.cart_item > div.cart_quantity").getText();
        int intQuantity = Integer.parseInt(cartQuantity);
        assertTrue(intQuantity > 0, "Количество товара должно быть больше 0");
        takeScreenshot();
    }

    @Test
    @Feature("Корзина")
    @Story("Удаление товара")
    @Severity(SeverityLevel.NORMAL)
    public void productRemoveFromCart() {
        addAndGoToCart();
        $("#remove-sauce-labs-backpack").click();
        $("#remove-sauce-labs-backpack").shouldNotBe(visible);
        takeScreenshot();
    }

    @Test
    @Feature("Заказ")
    @Story("Оформление заказа")
    @Severity(SeverityLevel.BLOCKER)
    public void makingOrder() {
        addAndGoToCart();
        $("#checkout").click();
        $("#first-name").setValue("Dany");
        $("#last-name").setValue("Wingman");
        $("#postal-code").setValue("456652");
        $("#continue").click();
        $("#finish").click();
        $("#checkout_complete_container > img").shouldBe(visible);
        takeScreenshot();
    }

    @Test
    @Feature("Авторизация")
    @Story("Выход из системы")
    @Severity(SeverityLevel.CRITICAL)
    public void logOut() {
        logIn();
        $("#react-burger-menu-btn").click();
        $("#logout_sidebar_link").click();
        $("#login-button").shouldBe(visible);
        takeScreenshot();
    }

    @AfterAll
    public static void end() {
        Selenide.closeWebDriver();
    }
}
