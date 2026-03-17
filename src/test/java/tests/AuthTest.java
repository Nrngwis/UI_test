package tests;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import page.AuthPage;

import static com.codeborne.selenide.Condition.visible;

public class AuthTest extends BaseTest {

    private final AuthPage authPage = new AuthPage();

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
    public void validInvalidUsersTest(String usernameValue, String passwordValue, LoginResult condition) {
        Allure.parameter("Username", usernameValue);
        Allure.parameter("Password", passwordValue);

        Selenide.open("https://www.saucedemo.com");

        if (condition == LoginResult.SUCCESSED) {
            authPage.logIn(usernameValue, passwordValue);
            authPage.getError().shouldNotBe(visible);
            System.out.println("Logged in!");
        } else if (condition == LoginResult.WRONG_CREDENTIALS) {
            authPage.logIn(usernameValue, passwordValue);
            authPage.getError().shouldBe(visible);
            String wrongCredText = authPage.getError().getText();
            attachError(wrongCredText);
            System.out.println(wrongCredText);
        } else if (condition == LoginResult.LOCKED_OUT) {
            authPage.logIn(usernameValue, passwordValue);
            String lockedOutText = authPage.getError().getText();
            attachError(lockedOutText);
            System.out.println(lockedOutText);
        }

        takeScreenshot();
    }

    @Test
    @Feature("Авторизация")
    @Story("Выход из системы")
    @Severity(SeverityLevel.CRITICAL)
    public void logOut() {
        authPage.logIn("standard_user", "secret_sauce");
        authPage.openMenuClick();
        authPage.logoutSidebarLinkClick();
        authPage.getLoginButton().shouldBe(visible);
        takeScreenshot();
    }
}
