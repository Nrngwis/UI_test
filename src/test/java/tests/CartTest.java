package tests;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;
import page.CartPage;
import page.MainPage;

import static com.codeborne.selenide.Condition.visible;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartTest extends BaseTest{

    MainPage mainPage = new MainPage();
    CartPage cartPage = new CartPage();

    @Test
    @Feature("Корзина")
    @Story("Добавление товара")
    @Severity(SeverityLevel.CRITICAL)
    public void productAddToCart() {
        mainPage.addAndGoToCart();
        int cartInt = cartPage.getCartQuantity();
        assertTrue(cartInt > 0, "Количество товара должно быть больше 0");
        takeScreenshot();
    }

    @Test
    @Feature("Корзина")
    @Story("Удаление товара")
    @Severity(SeverityLevel.NORMAL)
    public void productRemoveFromCart() {
        mainPage.addAndGoToCart();
        cartPage.removeBackpackClick();
        cartPage.getRemoveBackpack().shouldNotBe(visible);
        takeScreenshot();
    }
}
